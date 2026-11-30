package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.searchAllSessions: WhatsNewEntry
    get() = smaller(
        id = "search-all-sessions",
        day = "2026-11-03",
        title = localized(R.string.settings_whatsnew_entry_search_all_sessions_title),
        symbol = "magnifyingglass",
        summary = localized(R.string.settings_whatsnew_entry_search_all_sessions_summary),
    )
