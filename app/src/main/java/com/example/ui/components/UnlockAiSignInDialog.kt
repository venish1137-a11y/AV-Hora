package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.auth.AuthDialogState
import com.example.data.auth.AuthSessionState
import com.example.ui.designsystem.AvHoraPrimaryButton
import com.example.ui.designsystem.AvHoraSecondaryButton
import com.example.ui.designsystem.AvHoraStatusBadge
import com.example.ui.designsystem.AvHoraTheme
import com.example.ui.designsystem.AvHoraTone
import com.example.ui.theme.EditorialSerifFontFamily

/**
 * Premium minimal AV-HORA contextual sign-in modal.
 *
 * Shown ONLY when a guest explicitly triggers a protected AI intelligence or
 * Cloud Firestore account capability (or when an existing session expires).
 * Uses ONLY the existing supported authentication provider (Google Sign-In via
 * Jetpack Credential Manager). Cancelling returns cleanly to the current screen
 * without losing any guest chart or form data.
 */
@Composable
fun UnlockAiSignInDialog(
    dialogState: AuthDialogState,
    sessionState: AuthSessionState,
    onToggleAiConsent: (Boolean) -> Unit,
    onContinueWithGoogle: () -> Unit,
    onConfirmConsentOnly: () -> Unit,
    onDismiss: () -> Unit
) {
    if (!dialogState.isVisible) return

    val c = AvHoraTheme.colors
    val isAlreadyAuthenticated = sessionState is AuthSessionState.Authenticated
    val needsConsent = dialogState.requiresAiPrivacyConsent
    val canProceedWithPrimary = !dialogState.isSigningIn && (!needsConsent || dialogState.aiDataConsentGranted)

    Dialog(
        onDismissRequest = {
            if (!dialogState.isSigningIn) onDismiss()
        },
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = !dialogState.isSigningIn,
            dismissOnClickOutside = !dialogState.isSigningIn
        )
    ) {
        Surface(
            color = c.surface,
            shape = AvHoraTheme.radius.modalShape,
            border = BorderStroke(AvHoraTheme.borders.standard, c.borderAccent),
            shadowElevation = AvHoraTheme.shadows.modalElevation,
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .widthIn(max = 520.dp)
                .testTag("unlock_ai_signin_dialog")
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(c.goldContainer, CircleShape)
                                .border(AvHoraTheme.borders.standard, c.borderAccent, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isAlreadyAuthenticated) {
                                    Icons.Default.Shield
                                } else {
                                    Icons.Default.AutoAwesome
                                },
                                contentDescription = null,
                                tint = c.gold,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "AV-HORA · OPTIONAL INTELLIGENCE ACCESS",
                                style = AvHoraTheme.typography.inscriptionOverline,
                                color = c.gold
                            )
                            Text(
                                text = dialogState.title,
                                fontFamily = EditorialSerifFontFamily,
                                fontSize = 22.sp,
                                lineHeight = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = c.inkPrimary,
                                modifier = Modifier.testTag("unlock_ai_dialog_title")
                            )
                        }
                    }

                    IconButton(
                        onClick = { if (!dialogState.isSigningIn) onDismiss() },
                        modifier = Modifier.testTag("unlock_ai_dialog_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close sign-in dialog",
                            tint = c.inkSecondary
                        )
                    }
                }

                // Required Editorial Description
                Text(
                    text = dialogState.description,
                    style = AvHoraTheme.typography.body,
                    color = c.inkSecondary,
                    modifier = Modifier.testTag("unlock_ai_dialog_description")
                )

                // Contextual Requested Feature Pill
                dialogState.pendingAction?.let { pending ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AvHoraStatusBadge(
                            text = "Requested: ${pending.displayTitle}",
                            tone = AvHoraTone.GOLD
                        )
                        AvHoraStatusBadge(
                            text = "Resumes automatically",
                            tone = AvHoraTone.POSITIVE
                        )
                    }
                }

                // Authentication Error / Expired Session Banner (preserves guest data)
                val activeError = dialogState.errorMessage
                if (!activeError.isNullOrBlank()) {
                    Surface(
                        color = c.warningContainer,
                        shape = AvHoraTheme.radius.panelShape,
                        border = BorderStroke(AvHoraTheme.borders.standard, c.warning),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("unlock_ai_dialog_error_banner")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Default.ErrorOutline,
                                contentDescription = null,
                                tint = c.warning,
                                modifier = Modifier.size(18.dp)
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = if (dialogState.isSessionExpired) {
                                        "Session Expired — Sign In Again to Resume"
                                    } else {
                                        "Authentication Notice"
                                    },
                                    style = AvHoraTheme.typography.bodyCompact,
                                    fontWeight = FontWeight.Bold,
                                    color = c.warning
                                )
                                Text(
                                    text = activeError,
                                    style = AvHoraTheme.typography.bodyCompact,
                                    color = c.inkPrimary
                                )
                                Text(
                                    text = "Your local charts and birth details remain untouched.",
                                    style = AvHoraTheme.typography.caption,
                                    color = c.inkSecondary
                                )
                            }
                        }
                    }
                }

                // Clear Local vs Cloud Storage Distinction & Privacy Minimisation
                Surface(
                    color = c.surfaceSubtle,
                    shape = AvHoraTheme.radius.panelShape,
                    border = BorderStroke(AvHoraTheme.borders.hairline, c.borderSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Default.PhoneAndroid,
                                contentDescription = null,
                                tint = c.bronze,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Local Guest Storage: Charts, profiles, divisional tables, and classical references remain privately on this device without an account.",
                                style = AvHoraTheme.typography.caption,
                                color = c.inkSecondary
                            )
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Default.CloudDone,
                                contentDescription = null,
                                tint = c.gold,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Signed-In Account: Enables Firebase AI Logic interpretations and optional multi-device Cloud Firestore sync scoped strictly to your Google account.",
                                style = AvHoraTheme.typography.caption,
                                color = c.inkSecondary
                            )
                        }
                    }
                }

                // Explicit User Consent before Transmitting Private Birth Data to AI
                if (needsConsent) {
                    Surface(
                        color = if (dialogState.aiDataConsentGranted) c.positiveContainer.copy(alpha = 0.45f) else c.surfaceElevated,
                        shape = AvHoraTheme.radius.panelShape,
                        border = BorderStroke(
                            AvHoraTheme.borders.standard,
                            if (dialogState.aiDataConsentGranted) c.positive else c.border
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                role = Role.Checkbox,
                                enabled = !dialogState.isSigningIn
                            ) {
                                onToggleAiConsent(!dialogState.aiDataConsentGranted)
                            }
                            .testTag("unlock_ai_privacy_consent_row")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Checkbox(
                                checked = dialogState.aiDataConsentGranted,
                                onCheckedChange = { onToggleAiConsent(it) },
                                enabled = !dialogState.isSigningIn,
                                colors = CheckboxDefaults.colors(
                                    checkedColor = c.gold,
                                    checkmarkColor = c.onGold
                                ),
                                modifier = Modifier.testTag("unlock_ai_privacy_consent_checkbox")
                            )
                            Column(
                                modifier = Modifier.padding(top = 8.dp, end = 4.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = "Privacy & Data Minimisation Consent",
                                    style = AvHoraTheme.typography.bodyCompact,
                                    fontWeight = FontWeight.Bold,
                                    color = c.inkPrimary
                                )
                                Text(
                                    text = "I consent to send only the active chart's calculated astrological factors to Gemini AI to generate this interpretation. No passwords are ever stored locally.",
                                    style = AvHoraTheme.typography.caption,
                                    color = c.inkSecondary
                                )
                            }
                        }
                    }
                }

                HorizontalDivider(color = c.borderSubtle, thickness = AvHoraTheme.borders.hairline)

                // Primary Action: Existing Supported Google Sign-In Provider (or Consent Confirmation if already signed in)
                if (dialogState.isSigningIn) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(
                            color = c.gold,
                            strokeWidth = 2.5.dp,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Verifying Google session…",
                            style = AvHoraTheme.typography.bodyCompact,
                            color = c.inkSecondary
                        )
                    }
                } else if (isAlreadyAuthenticated && needsConsent) {
                    AvHoraPrimaryButton(
                        text = "Confirm Consent & Run AI Interpretation",
                        onClick = onConfirmConsentOnly,
                        enabled = dialogState.aiDataConsentGranted,
                        leadingIcon = Icons.Default.AutoAwesome,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "unlock_ai_confirm_consent_button"
                    )
                } else {
                    AvHoraPrimaryButton(
                        text = if (activeError != null) "Retry Sign in with Google" else "Sign in with Google",
                        onClick = onContinueWithGoogle,
                        enabled = canProceedWithPrimary,
                        leadingIcon = if (activeError != null) Icons.Default.Refresh else Icons.Default.LockOpen,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "unlock_ai_google_signin_button"
                    )
                }

                // Clear Cancel / Continue as Guest Option
                AvHoraSecondaryButton(
                    text = "Continue without signing in",
                    onClick = onDismiss,
                    enabled = !dialogState.isSigningIn,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "unlock_ai_continue_guest_button"
                )

                if (needsConsent && !dialogState.aiDataConsentGranted) {
                    Text(
                        text = "Tick the privacy consent checkbox above to enable AI submission, or continue without signing in to use all free astrology tools.",
                        style = AvHoraTheme.typography.caption,
                        color = c.bronze
                    )
                }
            }
        }
    }
}
