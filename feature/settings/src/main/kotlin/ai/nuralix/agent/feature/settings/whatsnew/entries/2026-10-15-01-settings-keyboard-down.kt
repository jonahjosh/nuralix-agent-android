package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.settingsKeyboardDown: WhatsNewEntry
    get() = smaller(
        id = "settings-keyboard-down",
        day = "2026-10-15",
        title = localized(R.string.settings_whatsnew_entry_settings_keyboard_down_title),
        symbol = "keyboard.chevron.compact.down",
        summary = localized(R.string.settings_whatsnew_entry_settings_keyboard_down_summary),
    )
