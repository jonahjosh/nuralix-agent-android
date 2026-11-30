package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.newSessionRecentProjects: WhatsNewEntry
    get() = feature(
        id = "new-session-recent-projects",
        day = "2026-10-11",
        title = localized(R.string.settings_whatsnew_entry_new_session_recent_projects_title),
        symbol = "folder",
        tint = Tint.teal,
        summary = localized(R.string.settings_whatsnew_entry_new_session_recent_projects_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_new_session_recent_projects_detail_1),
            localized(R.string.settings_whatsnew_entry_new_session_recent_projects_detail_2),
        ),
        example = localized(R.string.settings_whatsnew_entry_new_session_recent_projects_example),
        tryIt = Destination.NewSession,
    )
