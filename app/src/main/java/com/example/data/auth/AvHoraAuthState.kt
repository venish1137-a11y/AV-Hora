package com.example.data.auth

import com.example.data.interpretation.InterpretationTopic
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Explicit authentication session states for AV-HORA's public-first architecture.
 *
 * - [Guest]: Default initial state. All public astrology tools, charts, deterministic
 *   interpretations, classical library, and local device storage work without sign-in.
 * - [Authenticated]: Live validated Firebase Auth session. Unlocks protected AI synthesis
 *   and Google-scoped Cloud Firestore multi-device sync.
 * - [AuthenticationError]: Sign-in failure or expired/revoked session. Surfaces a clear
 *   error and retry path without ever erasing guest chart or form data.
 */
sealed interface AuthSessionState {
    data object Guest : AuthSessionState

    data class Authenticated(
        val userId: String,
        val displayName: String? = null,
        val email: String? = null,
        val isSessionVerified: Boolean = true
    ) : AuthSessionState

    data class AuthenticationError(
        val message: String,
        val isSessionExpired: Boolean = false,
        val lastKnownUserId: String? = null
    ) : AuthSessionState
}

/**
 * Result returned by the live authentication provider session validator
 * (e.g., Firebase Auth `user.getIdToken(false)`).
 */
sealed interface SessionValidationResult {
    data class Valid(
        val userId: String,
        val displayName: String? = null,
        val email: String? = null
    ) : SessionValidationResult

    data object Unauthenticated : SessionValidationResult

    data class Expired(val reason: String) : SessionValidationResult
}

/**
 * Resumable user actions that require authentication (and, for AI features,
 * explicit birth-data transmission consent).
 */
sealed interface ProtectedFeatureAction {
    val displayTitle: String
    val requiresAiPrivacyConsent: Boolean

    data class RunEvidenceAiInterpretation(
        val traditionId: String,
        val topic: InterpretationTopic,
        val customQuestion: String? = null
    ) : ProtectedFeatureAction {
        override val displayTitle: String = "12-Step AI Evidence Interpretation"
        override val requiresAiPrivacyConsent: Boolean = true
    }

    data class AskAiConsultation(
        val question: String
    ) : ProtectedFeatureAction {
        override val displayTitle: String = "AI Jyotish Term & Chart Explainer"
        override val requiresAiPrivacyConsent: Boolean = true
    }

    data object GenerateStructuredAiReading : ProtectedFeatureAction {
        override val displayTitle: String = "Structured AI Jyotish Reading"
        override val requiresAiPrivacyConsent: Boolean = true
    }

    data class SyncChartToCloud(
        val customTitle: String = ""
    ) : ProtectedFeatureAction {
        override val displayTitle: String = "Cloud Firestore Chart Sync"
        override val requiresAiPrivacyConsent: Boolean = false
    }

    data object EnableCloudAccountSync : ProtectedFeatureAction {
        override val displayTitle: String = "Account Cloud Sync & AI Access"
        override val requiresAiPrivacyConsent: Boolean = false
    }
}

/**
 * UI state for the contextual "Unlock AI Intelligence" sign-in modal.
 */
data class AuthDialogState(
    val isVisible: Boolean = false,
    val title: String = UNLOCK_AI_DIALOG_TITLE,
    val description: String = UNLOCK_AI_DIALOG_DESCRIPTION,
    val pendingAction: ProtectedFeatureAction? = null,
    val requiresAiPrivacyConsent: Boolean = true,
    val aiDataConsentGranted: Boolean = false,
    val isSigningIn: Boolean = false,
    val errorMessage: String? = null,
    val isSessionExpired: Boolean = false
) {
    companion object {
        const val UNLOCK_AI_DIALOG_TITLE: String = "Unlock AI Intelligence"
        const val UNLOCK_AI_DIALOG_DESCRIPTION: String =
            "Your astrology tools remain freely accessible. Sign in to access advanced AI-powered interpretations, personalised research and intelligent analysis."
    }
}

/**
 * Outcome of checking whether a protected AI or Cloud action may proceed immediately.
 */
sealed interface ProtectedGateDecision {
    data class Allow(val userId: String) : ProtectedGateDecision
    data class RequireSignInOrConsent(
        val reason: String,
        val isSessionExpired: Boolean = false
    ) : ProtectedGateDecision
}

/**
 * Pure-Kotlin coordinator managing AV-HORA's optional authentication flow:
 * 1. Always starts in [AuthSessionState.Guest] unless a verified user is reported.
 * 2. Validates sessions against the live auth provider before executing protected AI/Cloud calls.
 * 3. Stores the exact [ProtectedFeatureAction] so it automatically resumes after sign-in.
 * 4. Enforces explicit privacy consent before transmitting private birth details to AI.
 * 5. Guarantees cancellation, auth errors, and sign-out never discard guest chart state.
 */
class AvHoraAuthGateCoordinator(
    private val sessionValidator: suspend () -> SessionValidationResult
) {
    private val _sessionState = MutableStateFlow<AuthSessionState>(AuthSessionState.Guest)
    val sessionState: StateFlow<AuthSessionState> = _sessionState.asStateFlow()

    private val _dialogState = MutableStateFlow(AuthDialogState())
    val dialogState: StateFlow<AuthDialogState> = _dialogState.asStateFlow()

    private val _aiDataConsentGranted = MutableStateFlow(false)
    val aiDataConsentGranted: StateFlow<Boolean> = _aiDataConsentGranted.asStateFlow()

    /**
     * Synchronizes live auth state changes from Firebase Auth without discarding guest data.
     */
    fun syncObservedProviderUser(
        userId: String?,
        displayName: String? = null,
        email: String? = null
    ) {
        if (userId.isNullOrBlank()) {
            val current = _sessionState.value
            // Preserve explicit AuthenticationError while the dialog is open for retry
            if (current !is AuthSessionState.AuthenticationError || !_dialogState.value.isVisible) {
                _sessionState.value = AuthSessionState.Guest
            }
        } else {
            _sessionState.value = AuthSessionState.Authenticated(
                userId = userId,
                displayName = displayName,
                email = email,
                isSessionVerified = true
            )
        }
    }

    /**
     * Records the user's explicit consent (or revocation) for transmitting calculated birth
     * chart parameters to Gemini AI.
     */
    fun setAiDataConsent(granted: Boolean) {
        _aiDataConsentGranted.value = granted
        _dialogState.update { it.copy(aiDataConsentGranted = granted) }
    }

    /**
     * Opens the contextual sign-in modal voluntarily (e.g. from the subtle account menu
     * or the Cloud Sync section) without blocking any public feature.
     */
    fun openOptionalSignInDialog(
        action: ProtectedFeatureAction = ProtectedFeatureAction.EnableCloudAccountSync
    ) {
        val currentSession = _sessionState.value
        val existingError = (currentSession as? AuthSessionState.AuthenticationError)?.message
        val expired = (currentSession as? AuthSessionState.AuthenticationError)?.isSessionExpired == true
        _dialogState.value = AuthDialogState(
            isVisible = true,
            pendingAction = action,
            requiresAiPrivacyConsent = action.requiresAiPrivacyConsent,
            aiDataConsentGranted = _aiDataConsentGranted.value,
            isSigningIn = false,
            errorMessage = existingError,
            isSessionExpired = expired
        )
    }

    /**
     * Validates live authentication state and AI privacy consent before executing a
     * protected AI or Cloud feature. Never trusts stale local UI state alone.
     */
    suspend fun evaluateProtectedAction(
        action: ProtectedFeatureAction
    ): ProtectedGateDecision {
        return when (val validation = sessionValidator()) {
            is SessionValidationResult.Valid -> {
                _sessionState.value = AuthSessionState.Authenticated(
                    userId = validation.userId,
                    displayName = validation.displayName,
                    email = validation.email,
                    isSessionVerified = true
                )
                if (action.requiresAiPrivacyConsent && !_aiDataConsentGranted.value) {
                    _dialogState.value = AuthDialogState(
                        isVisible = true,
                        pendingAction = action,
                        requiresAiPrivacyConsent = true,
                        aiDataConsentGranted = false,
                        isSigningIn = false,
                        errorMessage = null,
                        isSessionExpired = false
                    )
                    ProtectedGateDecision.RequireSignInOrConsent(
                        reason = "Please review and confirm birth-data privacy consent before running AI synthesis."
                    )
                } else {
                    ProtectedGateDecision.Allow(userId = validation.userId)
                }
            }

            is SessionValidationResult.Unauthenticated -> {
                _sessionState.value = AuthSessionState.Guest
                _dialogState.value = AuthDialogState(
                    isVisible = true,
                    pendingAction = action,
                    requiresAiPrivacyConsent = action.requiresAiPrivacyConsent,
                    aiDataConsentGranted = _aiDataConsentGranted.value,
                    isSigningIn = false,
                    errorMessage = null,
                    isSessionExpired = false
                )
                ProtectedGateDecision.RequireSignInOrConsent(
                    reason = "Sign in is required to access ${action.displayTitle}."
                )
            }

            is SessionValidationResult.Expired -> {
                val previousUid = (_sessionState.value as? AuthSessionState.Authenticated)?.userId
                _sessionState.value = AuthSessionState.AuthenticationError(
                    message = validation.reason,
                    isSessionExpired = true,
                    lastKnownUserId = previousUid
                )
                _dialogState.value = AuthDialogState(
                    isVisible = true,
                    pendingAction = action,
                    requiresAiPrivacyConsent = action.requiresAiPrivacyConsent,
                    aiDataConsentGranted = _aiDataConsentGranted.value,
                    isSigningIn = false,
                    errorMessage = validation.reason,
                    isSessionExpired = true
                )
                ProtectedGateDecision.RequireSignInOrConsent(
                    reason = validation.reason,
                    isSessionExpired = true
                )
            }
        }
    }

    /**
     * Fail-fast backend-boundary guard for protected endpoints (Cloud writes/deletes or AI calls).
     * Does NOT open UI modals; rejects unauthenticated callers immediately.
     */
    suspend fun verifyDirectProtectedAccess(requiresAiConsent: Boolean): ProtectedGateDecision {
        return when (val validation = sessionValidator()) {
            is SessionValidationResult.Valid -> {
                if (requiresAiConsent && !_aiDataConsentGranted.value) {
                    ProtectedGateDecision.RequireSignInOrConsent(
                        reason = "Explicit birth-data privacy consent is required before calling AI services."
                    )
                } else {
                    _sessionState.value = AuthSessionState.Authenticated(
                        userId = validation.userId,
                        displayName = validation.displayName,
                        email = validation.email,
                        isSessionVerified = true
                    )
                    ProtectedGateDecision.Allow(validation.userId)
                }
            }

            is SessionValidationResult.Unauthenticated -> {
                _sessionState.value = AuthSessionState.Guest
                ProtectedGateDecision.RequireSignInOrConsent(
                    reason = "Authentication required: unauthenticated request rejected."
                )
            }

            is SessionValidationResult.Expired -> {
                _sessionState.value = AuthSessionState.AuthenticationError(
                    message = validation.reason,
                    isSessionExpired = true
                )
                ProtectedGateDecision.RequireSignInOrConsent(
                    reason = validation.reason,
                    isSessionExpired = true
                )
            }
        }
    }

    fun onSignInStarted() {
        _dialogState.update { it.copy(isSigningIn = true, errorMessage = null) }
    }

    /**
     * Completes contextual authentication, dismisses the dialog, and returns the queued
     * [ProtectedFeatureAction] so the caller can automatically resume it without asking
     * the user to repeat their request.
     */
    fun onSignInSucceeded(
        userId: String,
        displayName: String? = null,
        email: String? = null,
        aiConsentGranted: Boolean = _aiDataConsentGranted.value
    ): ProtectedFeatureAction? {
        if (aiConsentGranted) {
            _aiDataConsentGranted.value = true
        }
        _sessionState.value = AuthSessionState.Authenticated(
            userId = userId,
            displayName = displayName,
            email = email,
            isSessionVerified = true
        )
        val actionToResume = _dialogState.value.pendingAction
        _dialogState.value = AuthDialogState(
            isVisible = false,
            pendingAction = null,
            aiDataConsentGranted = _aiDataConsentGranted.value
        )
        return actionToResume
    }

    /**
     * Used when an already-authenticated user confirms AI data consent inside the dialog.
     * Dismisses the dialog and returns the pending action to execute immediately.
     */
    fun confirmConsentForAuthenticatedUser(): ProtectedFeatureAction? {
        if (_sessionState.value !is AuthSessionState.Authenticated) return null
        _aiDataConsentGranted.value = true
        val actionToResume = _dialogState.value.pendingAction
        _dialogState.value = AuthDialogState(
            isVisible = false,
            pendingAction = null,
            aiDataConsentGranted = true
        )
        return actionToResume
    }

    /**
     * Handles authentication failure while keeping the dialog open for retry and
     * preserving all guest chart state and the pending action.
     */
    fun onSignInFailed(message: String, isSessionExpired: Boolean = false) {
        val cleanMessage = message.ifBlank { "Authentication could not be completed. Please try again." }
        _sessionState.value = AuthSessionState.AuthenticationError(
            message = cleanMessage,
            isSessionExpired = isSessionExpired
        )
        _dialogState.update {
            it.copy(
                isVisible = true,
                isSigningIn = false,
                errorMessage = cleanMessage,
                isSessionExpired = isSessionExpired
            )
        }
    }

    /**
     * Dismisses the contextual sign-in dialog cleanly, clears the pending action,
     * and returns the user to their current screen with zero guest data loss.
     */
    fun onSignInCancelled() {
        val current = _sessionState.value
        if (current is AuthSessionState.AuthenticationError && !current.isSessionExpired) {
            _sessionState.value = AuthSessionState.Guest
        }
        _dialogState.value = AuthDialogState(
            isVisible = false,
            pendingAction = null,
            aiDataConsentGranted = _aiDataConsentGranted.value
        )
    }

    /**
     * Handles explicit user sign-out cleanly without discarding local guest chart state.
     */
    fun onSignedOut() {
        _sessionState.value = AuthSessionState.Guest
        _dialogState.value = AuthDialogState(
            isVisible = false,
            pendingAction = null,
            aiDataConsentGranted = _aiDataConsentGranted.value
        )
    }
}
