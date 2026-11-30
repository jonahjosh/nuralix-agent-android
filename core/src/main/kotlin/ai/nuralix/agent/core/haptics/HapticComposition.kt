package ai.nuralix.agent.core.haptics

import android.os.Build
import android.os.VibrationEffect
import android.os.VibrationEffect.Composition
import androidx.annotation.RequiresApi

/** Composition primitives arrived with Android 12; older devices use [LiveHaptics]'s fallback. */
@RequiresApi(Build.VERSION_CODES.S)
internal fun compositionEffect(feedback: HapticFeedback): VibrationEffect {
    val composition = VibrationEffect.startComposition()
    when (feedback) {
        HapticFeedback.Selection -> composition.addPrimitive(Composition.PRIMITIVE_TICK, 0.6f)
        is HapticFeedback.Impact -> {
            val (primitive, base) = when (feedback.style) {
                HapticFeedback.Style.Light -> Composition.PRIMITIVE_CLICK to 0.5f
                HapticFeedback.Style.Medium -> Composition.PRIMITIVE_CLICK to 0.8f
                HapticFeedback.Style.Heavy -> Composition.PRIMITIVE_CLICK to 1f
                HapticFeedback.Style.Soft -> Composition.PRIMITIVE_LOW_TICK to 0.9f
                HapticFeedback.Style.Rigid -> Composition.PRIMITIVE_TICK to 1f
            }
            composition.addPrimitive(primitive, (base * feedback.intensity).coerceIn(0f, 1f))
        }
        is HapticFeedback.Notification -> when (feedback.kind) {
            // UINotificationFeedbackGenerator's patterns: two rising taps, two even, three falling.
            HapticFeedback.Kind.Success -> composition
                .addPrimitive(Composition.PRIMITIVE_CLICK, 0.5f)
                .addPrimitive(Composition.PRIMITIVE_CLICK, 1f, 90)
            HapticFeedback.Kind.Warning -> composition
                .addPrimitive(Composition.PRIMITIVE_CLICK, 0.9f)
                .addPrimitive(Composition.PRIMITIVE_CLICK, 0.9f, 140)
            HapticFeedback.Kind.Error -> composition
                .addPrimitive(Composition.PRIMITIVE_CLICK, 1f)
                .addPrimitive(Composition.PRIMITIVE_CLICK, 0.8f, 70)
                .addPrimitive(Composition.PRIMITIVE_CLICK, 0.6f, 70)
        }
    }
    return composition.compose()
}
