package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.sessionListSidebarGrey: WhatsNewEntry
    get() = smaller(
        id = "session-list-sidebar-grey",
        day = "2026-10-15",
        title = localized(R.string.settings_whatsnew_entry_session_list_sidebar_grey_title),
        symbol = "sidebar.left",
        summary = localized(R.string.settings_whatsnew_entry_session_list_sidebar_grey_summary),
    )
