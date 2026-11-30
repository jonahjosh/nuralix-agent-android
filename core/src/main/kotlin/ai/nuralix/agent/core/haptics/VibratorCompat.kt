package ai.nuralix.agent.core.haptics

import android.content.Context
import android.os.Build
import android.os.Vibrator
import android.os.VibratorManager

/** The device vibrator on every supported API (the manager arrived in Android 12). */
fun appVibrator(context: Context): Vibrator {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        return (context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager).defaultVibrator
    }
    @Suppress("DEPRECATION")
    return context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
}
