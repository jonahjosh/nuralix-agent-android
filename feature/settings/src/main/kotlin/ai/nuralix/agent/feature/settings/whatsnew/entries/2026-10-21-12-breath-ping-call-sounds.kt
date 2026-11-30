package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.breathPingCallSounds: WhatsNewEntry
    get() = smaller(
        id = "breath-ping-call-sounds",
        day = "2026-10-21",
        title = localized(R.string.settings_whatsnew_entry_breath_ping_call_sounds_title),
        symbol = "speaker.wave.1",
        summary = localized(R.string.settings_whatsnew_entry_breath_ping_call_sounds_summary),
    )
