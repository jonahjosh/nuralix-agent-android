package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.requestDictationLastLine: WhatsNewEntry
    get() = smaller(
        id = "request-dictation-last-line",
        day = "2026-10-21",
        title = localized(R.string.settings_whatsnew_entry_request_dictation_last_line_title),
        symbol = "mic",
        summary = localized(R.string.settings_whatsnew_entry_request_dictation_last_line_summary),
    )
