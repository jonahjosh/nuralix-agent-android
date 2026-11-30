package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.attachmentMenuHold: WhatsNewEntry
    get() = feature(
        id = "attachment-menu-hold",
        day = "2026-10-07",
        title = localized(R.string.settings_whatsnew_entry_attachment_menu_hold_title),
        symbol = "plus",
        tint = Tint.blue,
        summary = localized(R.string.settings_whatsnew_entry_attachment_menu_hold_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_attachment_menu_hold_detail_1),
            localized(R.string.settings_whatsnew_entry_attachment_menu_hold_detail_2),
        ),
        example = localized(R.string.settings_whatsnew_entry_attachment_menu_hold_example),
    )
