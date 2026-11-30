package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.smartDictationAudio: WhatsNewEntry
    get() = smaller(
        id = "smart-dictation-audio",
        day = "2026-10-19",
        title = localized(R.string.settings_whatsnew_entry_smart_dictation_audio_title),
        symbol = "waveform",
        summary = localized(R.string.settings_whatsnew_entry_smart_dictation_audio_summary),
    )
