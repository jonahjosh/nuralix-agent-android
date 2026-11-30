package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.signInFailedEditServer: WhatsNewEntry
    get() = smaller(
        id = "sign-in-failed-edit-server",
        day = "2026-10-24",
        title = localized(R.string.settings_whatsnew_entry_sign_in_failed_edit_server_title),
        symbol = "key",
        summary = localized(R.string.settings_whatsnew_entry_sign_in_failed_edit_server_summary),
    )
