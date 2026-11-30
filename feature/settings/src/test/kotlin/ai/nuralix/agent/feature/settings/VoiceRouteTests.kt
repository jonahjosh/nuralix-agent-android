package ai.nuralix.agent.feature.settings

import ai.nuralix.agent.core.sharing.SharedKeys
import ai.nuralix.agent.core.testing.TestIsolationRule
import ai.nuralix.agent.feature.voice.ServerVoiceProvider
import ai.nuralix.agent.feature.voice.ServerVoiceSupport
import ai.nuralix.agent.feature.voice.VoiceEngine
import ai.nuralix.agent.feature.voice.VoiceKeySource
import ai.nuralix.agent.feature.voice.VoiceProvider
import ai.nuralix.agent.feature.voice.VoiceRoutePreferences
import ai.nuralix.agent.feature.voice.VoiceServerChoice
import ai.nuralix.agent.feature.voice.VoiceSharedKeys
import ai.nuralix.agent.server.OpenCodeServer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class VoiceRouteTests {
    @get:Rule val isolation = TestIsolationRule()

    private val server = OpenCodeServer(url = "http://localhost:4096", username = "", password = "")

    /** Each test's in-memory shared store starts from these values. */
    private fun preserveSettings(): SettingsTestShared {
        val shared = SettingsTestShared()
        shared.set(SharedKeys.voiceModeEnabled, true)
        shared.set(VoiceSharedKeys.voiceEngine, VoiceEngine.gptLive)
        shared.set(SharedKeys.openAIAPIKey, null)
        shared.set(SharedKeys.xaiAPIKey, null)
        shared.set(VoiceSharedKeys.serverVoiceProvider, ServerVoiceProvider.openAI)
        shared.set(VoiceSharedKeys.voiceServerChoice, VoiceServerChoice.Automatic)
        shared.set(VoiceSharedKeys.serverVoiceSupportByServer, emptyMap())
        return shared
    }

    @Test fun inactiveGeminiNeverDisablesThePhoneKeyAcrossEntryPoints() {
        val shared = preserveSettings()
        shared.set(VoiceSharedKeys.voiceServerChoice, VoiceServerChoice.Phone)
        shared.set(VoiceSharedKeys.serverVoiceProvider, ServerVoiceProvider.geminiLive)
        shared.read { assertFalse(VoiceRoutePreferences().isAvailable(server)) }

        shared.set(SharedKeys.openAIAPIKey, "sk-phone")
        shared.read {
            val settings = VoiceSettingsFeature.State(server = server)
            assertEquals(VoiceKeySource.Phone(VoiceProvider.openAI), settings.keySource)
            assertEquals("OpenAI Key", settings.keyRowTitle)
            assertTrue(VoiceRoutePreferences().isAvailable(server))
        }
    }

    @Test fun grokSuppressesUnrelatedServerErrors() {
        val shared = preserveSettings()
        shared.set(VoiceSharedKeys.serverVoiceSupportByServer, mapOf(server.persistenceID to ServerVoiceSupport.unsupported))
        val settings = VoiceSettingsFeature.State(server = server)
        shared.set(VoiceSharedKeys.voiceEngine, VoiceEngine.grok)
        shared.read {
            assertEquals(VoiceKeySource.Phone(VoiceProvider.xAI), settings.keySource)
            assertEquals("xAI Key", settings.keyRowTitle)
        }
    }
}
