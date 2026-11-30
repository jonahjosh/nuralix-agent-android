package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.queuedMessagesFittedSheet: WhatsNewEntry
    get() = smaller(
        id = "queued-messages-fitted-sheet",
        day = "2026-10-14",
        title = localized(R.string.settings_whatsnew_entry_queued_messages_fitted_sheet_title),
        symbol = "text.bubble",
        summary = localized(R.string.settings_whatsnew_entry_queued_messages_fitted_sheet_summary),
    )
