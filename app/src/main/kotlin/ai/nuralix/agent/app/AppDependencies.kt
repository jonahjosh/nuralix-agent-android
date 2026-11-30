package ai.nuralix.agent.app

import ai.nuralix.agent.core.dependencies.DependencyValues
import ai.nuralix.agent.core.dependencies.dependency
import ai.nuralix.agent.core.diagnostics.DiagnosticsErrorCategory
import ai.nuralix.agent.core.diagnostics.DiagnosticsRecorder
import ai.nuralix.agent.core.diagnostics.LabMarks
import ai.nuralix.agent.core.tuning.DeveloperMode
import ai.nuralix.agent.feature.composer.PendingPrompt
import ai.nuralix.agent.feature.composer.PromptOutbox
import ai.nuralix.agent.feature.composer.ComposerFileAttachment
import ai.nuralix.agent.feature.voice.ShutterSystemSound
import ai.nuralix.agent.feature.voice.VoiceAdmissionRecorder
import ai.nuralix.agent.feature.voice.VoiceCallDiagnostics
import ai.nuralix.agent.feature.voice.VoiceCallLogUploadClient
import ai.nuralix.agent.feature.voice.VoiceDiagnostics
import ai.nuralix.agent.feature.voice.VoiceLogUploader
import ai.nuralix.agent.feature.voice.VoiceScreenActivityRegistry
import ai.nuralix.agent.server.DeveloperModeUploads
import ai.nuralix.agent.devtools.SavedVoiceLogUploads
import ai.nuralix.agent.feature.voice.AudioSessionOwner
import ai.nuralix.agent.feature.voice.VoiceCallLogClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import ai.nuralix.agent.core.capture.ScreenCaptureShutterSound
import ai.nuralix.agent.core.sound.AudioSessionIdleState
import android.app.Activity
import android.app.Application
import android.os.Bundle
import java.util.Locale

/**
 * Cross-module services installed at the root because they live above the module that calls them.
 */
internal object AppDependencies {
    /** Detached uploads. */
    private val uploadScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun install(application: Application) {
        val registry = VoiceScreenActivityRegistry()
        DependencyValues.installRoot {
            // Sound Effects borrow the idle audio session through voice's owner: none plays while a
            // call, dictation or media holds it.
            this[AudioSessionIdleState] = object : AudioSessionIdleState {
                override fun <T> withIdleState(body: (isIdle: Boolean) -> T): T =
                    dependency(AudioSessionOwner).withIdleState(body)

                override fun onHolderActivating(stop: () -> Unit) =
                    dependency(AudioSessionOwner).onHolderActivating(stop)
            }
            this[ScreenCaptureShutterSound] = ShutterSystemSound.live()
            // `PromptOutbox.recordAdmitted` with the send voice made.
            this[VoiceAdmissionRecorder] = VoiceAdmissionRecorder { prompt, sessionID, serverKey ->
                dependency(PromptOutbox).recordAdmitted(
                    PendingPrompt(
                        messageID = prompt.messageID,
                        text = prompt.text,
                        attachments = emptyList(),
                        files = prompt.files.map { ComposerFileAttachment(uploaded = it) },
                        ownsRun = prompt.ownsRun,
                        delivery = prompt.delivery,
                        requestEpoch = prompt.requestEpoch,
                    ),
                    sessionID,
                    serverKey,
                )
            }
            this[VoiceLogUploader] = VoiceLogUploader(
                isEnabled = { DeveloperMode.isEnabled },
                upload = { log -> DeveloperModeUploads.uploadVoiceLog(log.id, log.boundedJSON()) },
                url = { id -> "${DeveloperModeUploads.webURL()}/${id.toString().uppercase(Locale.ROOT)}" },
            )
            // A finished call's log, uploaded when Developer Mode is on (the recorder gates it).
            this[VoiceCallLogUploadClient] = VoiceCallLogUploadClient { log ->
                DeveloperModeUploads.uploadVoiceLog(log.id, log.boundedJSON())
            }
            // Every saved call log goes up, detached.
            this[SavedVoiceLogUploads] = SavedVoiceLogUploads {
                uploadScope.launch {
                    for (log in dependency(VoiceCallLogClient).list()) DeveloperModeUploads.uploadVoiceLog(log.id, log.boundedJSON())
                }
            }
            this[VoiceDiagnostics] = VoiceDiagnostics(
                voice = { name, sessionID, detail, excerpt -> DiagnosticsRecorder.shared.recordVoice(name, sessionID, detail, excerpt) },
                labMark = { name -> LabMarks.mark(name) },
            )
            this[VoiceCallDiagnostics] = VoiceCallDiagnostics(
                recordMark = { name -> DiagnosticsRecorder.shared.recordMark(name, null) },
                recordSocketEvent = { event ->
                    DiagnosticsRecorder.shared.recordVoiceSocketEvent(
                        name = event.name,
                        domain = event.domain,
                        code = event.code,
                        closeCode = event.closeCode,
                        underlyingDomain = event.underlyingDomain,
                        underlyingCode = event.underlyingCode,
                        closeReason = event.closeReason,
                        errorCategory = event.errorCategory?.let(::errorCategory),
                    )
                },
            )
            this[VoiceScreenActivityRegistry] = registry
        }
        // The call's screen hold goes to whichever activity is in front.
        application.registerActivityLifecycleCallbacks(
            object : Application.ActivityLifecycleCallbacks {
                override fun onActivityResumed(activity: Activity) = registry.attach(activity)
                override fun onActivityPaused(activity: Activity) = registry.detach(activity)
                override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) = Unit
                override fun onActivityStarted(activity: Activity) = Unit
                override fun onActivityStopped(activity: Activity) = Unit
                override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit
                override fun onActivityDestroyed(activity: Activity) = Unit
            },
        )
    }

    /** Voice's category description (`unauthorized`, `server(500)`, …) as the recorder's. */
    private fun errorCategory(description: String): DiagnosticsErrorCategory = when (description) {
        "unauthorized" -> DiagnosticsErrorCategory.Unauthorized
        "notFound" -> DiagnosticsErrorCategory.NotFound
        "timeout" -> DiagnosticsErrorCategory.Timeout
        "offline" -> DiagnosticsErrorCategory.Offline
        "cancelled" -> DiagnosticsErrorCategory.Cancelled
        else -> description.removePrefix("server(").removeSuffix(")").toIntOrNull()?.let { DiagnosticsErrorCategory.Server(it) }
            ?: DiagnosticsErrorCategory.Transport
    }
}
