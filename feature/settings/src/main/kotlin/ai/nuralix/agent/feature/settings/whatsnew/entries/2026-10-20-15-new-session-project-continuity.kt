package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.newSessionProjectContinuity: WhatsNewEntry
    get() = smaller(
        id = "new-session-project-continuity",
        day = "2026-10-20",
        title = localized(R.string.settings_whatsnew_entry_new_session_project_continuity_title),
        symbol = "folder",
        summary = localized(R.string.settings_whatsnew_entry_new_session_project_continuity_summary),
    )
