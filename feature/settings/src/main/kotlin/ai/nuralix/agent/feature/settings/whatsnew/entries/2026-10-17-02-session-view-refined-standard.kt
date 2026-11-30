package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.sessionViewRefinedStandard: WhatsNewEntry
    get() = smaller(
        id = "session-view-refined-standard",
        day = "2026-10-17",
        title = localized(R.string.settings_whatsnew_entry_session_view_refined_standard_title),
        symbol = "textformat.size",
        summary = localized(R.string.settings_whatsnew_entry_session_view_refined_standard_summary),
    )
