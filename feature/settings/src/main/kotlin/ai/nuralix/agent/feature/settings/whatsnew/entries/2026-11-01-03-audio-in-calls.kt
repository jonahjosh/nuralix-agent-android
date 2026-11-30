package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.audioInCalls: WhatsNewEntry
    get() = smaller(
        id = "audio-in-calls",
        day = "2026-11-01",
        title = localized(R.string.settings_whatsnew_entry_audio_in_calls_title),
        symbol = "music.note",
        summary = localized(R.string.settings_whatsnew_entry_audio_in_calls_summary),
    )
