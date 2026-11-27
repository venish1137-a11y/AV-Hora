# Security Specification (`security_spec.md`)

## 1. Data Invariants
1. **Authenticated Multi-Tenant Isolation**: Every horoscope record under `/users/{userId}/horoscopes/{horoscopeId}` belongs strictly to the authenticated user where `request.auth.uid == userId` and `data.userId == request.auth.uid`.
2. **Strict Schema & Bounds Validation**: All string fields (`title`, `date`, `time`, `place`, `rawJsonResponse`, `lagnaName`, `moonRasiName`, `nakshatraName`, optional `aiReading`) must be strings within explicit character bounds. Coordinates (`latitude` in `[-90, 90]`, `longitude` in `[-180, 180]`, `timezone` in `[-14, 14]`) must be valid numbers.
3. **Temporal & Ownership Immutability**: `userId` and `createdAt` are immutable on update. Both `createdAt` and `updatedAt` must be valid Firestore `timestamp` objects `<= request.time`.

## 2. The "Dirty Dozen" Payloads
1. **Unauthenticated Read/Write**: `auth = null` attempting `get`, `list`, `create`, `update`, or `delete` on `/users/alice_123/horoscopes/h1`.
2. **Cross-User Read (`bob_456` reading `alice_123`)**: `auth.uid = "bob_456"` attempting `get` or `list` on `/users/alice_123/horoscopes/h1`.
3. **Identity Spoofing on Create**: `auth.uid = "alice_123"` creating `/users/alice_123/horoscopes/h1` with `{"userId": "bob_456", ...}`.
4. **Shadow Update / Ghost Field Injection**: Updating `/users/alice_123/horoscopes/h1` with an undeclared field `{"isVerified": true}`.
5. **Immutable Field Mutation (`userId`)**: Updating `/users/alice_123/horoscopes/h1` to change `userId` to `"bob_456"`.
6. **Immutable Field Mutation (`createdAt`)**: Updating `/users/alice_123/horoscopes/h1` with a mutated `createdAt` timestamp.
7. **Future Timestamp Injection**: Creating a document with `createdAt` or `updatedAt` in the future (`> request.time`).
8. **Type Poisoning on Coordinates**: Creating a document with `"latitude": "12.9716"` (string instead of number) or out-of-range `"latitude": 145.0`.
9. **Resource Exhaustion / Oversized Title**: Creating or updating a document with a `title` exceeding 120 characters.
10. **Missing Required Keys on Create**: Creating a document omitting `place` or `rawJsonResponse`.
11. **Path ID Poisoning**: Creating a document with invalid characters in `{horoscopeId}` or `{userId}`.
12. **Unauthorized Field Mutation on Update**: Attempting to mutate immutable birth coordinate fields (`latitude` or `date`) during a partial `update` action that only permits updating `title`, `aiReading`, `rawJsonResponse`, `lagnaName`, `moonRasiName`, `nakshatraName`, and `updatedAt`.

## 3. Red Team Audit & Conflict Report
- **Identity Spoofing**: Blocked by `request.auth.uid == userId && incoming().userId == request.auth.uid` on create and `incoming().userId == existing().userId` on update.
- **Shadow Update**: Blocked by `incoming().keys().hasOnly(...)` on create and `incoming().diff(existing()).affectedKeys().hasOnly(...)` on update.
- **Value Poisoning**: Blocked by wrapping the entire `allow update` and `allow create` blocks in `isValidHoroscope(incoming())`.
- **Query Trust Test**: `allow list` verifies `isSignedIn() && request.auth.uid == userId && existing().userId == request.auth.uid`.
