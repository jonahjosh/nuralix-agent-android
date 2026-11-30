package ai.nuralix.agent.feature.settings

import ai.nuralix.agent.core.testing.TestIsolationRule
import ai.nuralix.agent.feature.voice.ServerVoiceProvider
import ai.nuralix.agent.feature.voice.VoiceEngine
import ai.nuralix.agent.feature.voice.VoiceKeySource
import ai.nuralix.agent.feature.voice.VoiceProvider
import ai.nuralix.agent.feature.voice.VoiceSharedKeys
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class VoiceRoutingBaselineTests {
    @get:Rule val isolation = TestIsolationRule()

    @Test fun aServerNeverHidesGroksPhoneKey() {
        val shared = SettingsTestShared()
        val state = VoiceSettingsFeature.State()
        shared.set(VoiceSharedKeys.voiceEngine, VoiceEngine.grok)
        for (provider in ServerVoiceProvider.entries) {
            shared.set(VoiceSharedKeys.serverVoiceProvider, provider)
            shared.read {
                assertEquals(VoiceKeySource.Phone(VoiceProvider.xAI), state.keySource)
                assertEquals("xAI Key", state.keyRowTitle)
            }
        }
    }
}
