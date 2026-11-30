package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.moveSessionFolderGone: WhatsNewEntry
    get() = smaller(
        id = "move-session-folder-gone",
        day = "2026-10-31",
        title = localized(R.string.settings_whatsnew_entry_move_session_folder_gone_title),
        symbol = "folder",
        summary = localized(R.string.settings_whatsnew_entry_move_session_folder_gone_summary),
    )
