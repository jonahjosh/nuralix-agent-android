package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.keyboardMenusAndHeader: WhatsNewEntry
    get() = smaller(
        id = "keyboard-menus-and-header",
        day = "2026-10-14",
        title = localized(R.string.settings_whatsnew_entry_keyboard_menus_and_header_title),
        symbol = "keyboard",
        summary = localized(R.string.settings_whatsnew_entry_keyboard_menus_and_header_summary),
    )
