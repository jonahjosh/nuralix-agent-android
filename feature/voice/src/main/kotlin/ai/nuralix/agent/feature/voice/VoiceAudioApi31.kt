package ai.nuralix.agent.feature.voice

import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.os.Build
import androidx.annotation.RequiresApi
import java.util.concurrent.Executor

/** Communication-device routing and mode callbacks, which arrived with Android 12. */
@RequiresApi(Build.VERSION_CODES.S)
internal object VoiceAudioApi31 {
    fun modeListener(onChange: () -> Unit): AudioManager.OnModeChangedListener =
        AudioManager.OnModeChangedListener { onChange() }

    fun registerModeListener(manager: AudioManager, executor: Executor, listener: Any) {
        manager.addOnModeChangedListener(executor, listener as AudioManager.OnModeChangedListener)
    }

    fun unregisterModeListener(manager: AudioManager, listener: Any) {
        manager.removeOnModeChangedListener(listener as AudioManager.OnModeChangedListener)
    }

    fun communicationDevice(manager: AudioManager): AudioDeviceInfo? = manager.communicationDevice

    fun availableCommunicationDevices(manager: AudioManager): List<AudioDeviceInfo> = manager.availableCommunicationDevices

    fun setCommunicationDevice(manager: AudioManager, device: AudioDeviceInfo): Boolean = manager.setCommunicationDevice(device)

    fun clearCommunicationDevice(manager: AudioManager) {
        manager.clearCommunicationDevice()
    }
}
