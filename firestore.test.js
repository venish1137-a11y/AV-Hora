const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validPayload(userId, now = new Date()) {
  return {
    userId: userId,
    title: "Bengaluru Natal Chart",
    date: "1990-01-01",
    time: "06:30:00",
    latitude: 12.9716,
    longitude: 77.5946,
    timezone: 5.5,
    place: "Bengaluru",
    rawJsonResponse: "{\"ascendant\":\"Sagittarius\"}",
    lagnaName: "Dhanu (Sagittarius)",
    moonRasiName: "Kumbha (Aquarius)",
    nakshatraName: "Shatabhisha",
    aiReading: "Strong Dharma-Karmadhipati yoga in the 1st house.",
    createdAt: now,
    updatedAt: now,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or create horoscopes", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("horoscopes").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("horoscopes").doc("h1").set(validPayload(ALICE_UID))
  );
});

test("Authenticated owner can create, get, list, update, and delete their own horoscope", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const docRef = aliceDb.collection("users").doc(ALICE_UID).collection("horoscopes").doc("chart_1");

  await assertSucceeds(docRef.set(validPayload(ALICE_UID)));
  await assertSucceeds(docRef.get());
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("horoscopes").get()
  );
  await assertSucceeds(
    docRef.update({
      title: "Updated Bengaluru Chart",
      aiReading: "Detailed Jyotish synthesis.",
      updatedAt: new Date(),
    })
  );
  await assertSucceeds(docRef.delete());
});

test("Authenticated user cannot read, update, or delete another user's horoscope", async () => {
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context
      .firestore()
      .collection("users")
      .doc(ALICE_UID)
      .collection("horoscopes")
      .doc("chart_1")
      .set(validPayload(ALICE_UID));
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const aliceDocFromBob = bobDb.collection("users").doc(ALICE_UID).collection("horoscopes").doc("chart_1");

  await assertFails(aliceDocFromBob.get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("horoscopes").get());
  await assertFails(aliceDocFromBob.update({ title: "Hacked", updatedAt: new Date() }));
  await assertFails(aliceDocFromBob.delete());
});

test("Shadow update with undeclared ghost field or invalid coordinate is rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const docRef = aliceDb.collection("users").doc(ALICE_UID).collection("horoscopes").doc("chart_1");
  await assertSucceeds(docRef.set(validPayload(ALICE_UID)));

  // Ghost field injection
  await assertFails(
    docRef.update({
      title: "Valid Title",
      isVerified: true,
      updatedAt: new Date(),
    })
  );

  // Out-of-bounds latitude on create
  const badRef = aliceDb.collection("users").doc(ALICE_UID).collection("horoscopes").doc("chart_bad");
  await assertFails(
    badRef.set({
      ...validPayload(ALICE_UID),
      latitude: 135.0,
    })
  );
});
