package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.renameClearButton: WhatsNewEntry
    get() = smaller(
        id = "rename-clear-button",
        day = "2026-11-07",
        title = localized(R.string.settings_whatsnew_entry_rename_clear_button_title),
        symbol = "xmark.circle",
        summary = localized(R.string.settings_whatsnew_entry_rename_clear_button_summary),
    )
