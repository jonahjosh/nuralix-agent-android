package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.composerKeyboardWidth: WhatsNewEntry
    get() = smaller(
        id = "composer-keyboard-width",
        day = "2026-11-05",
        title = localized(R.string.settings_whatsnew_entry_composer_keyboard_width_title),
        symbol = "arrow.left.and.right",
        summary = localized(R.string.settings_whatsnew_entry_composer_keyboard_width_summary),
    )
