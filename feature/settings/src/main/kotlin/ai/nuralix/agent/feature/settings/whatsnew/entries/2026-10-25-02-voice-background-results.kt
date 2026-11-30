package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.voiceBackgroundResults: WhatsNewEntry
    get() = smaller(
        id = "voice-background-results",
        day = "2026-10-25",
        title = localized(R.string.settings_whatsnew_entry_voice_background_results_title),
        symbol = "waveform",
        summary = localized(R.string.settings_whatsnew_entry_voice_background_results_summary),
    )
