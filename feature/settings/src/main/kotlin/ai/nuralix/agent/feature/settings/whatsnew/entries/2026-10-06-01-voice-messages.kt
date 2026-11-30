package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.voiceMessages: WhatsNewEntry
    get() = smaller(
        id = "voice-messages",
        day = "2026-10-06",
        title = localized(R.string.settings_whatsnew_entry_voice_messages_title),
        symbol = "waveform",
        summary = localized(R.string.settings_whatsnew_entry_voice_messages_summary),
    )
