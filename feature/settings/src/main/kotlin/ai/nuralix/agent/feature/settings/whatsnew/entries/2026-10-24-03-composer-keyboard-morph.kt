package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.composerKeyboardMorph: WhatsNewEntry
    get() = smaller(
        id = "composer-keyboard-morph",
        day = "2026-10-24",
        title = localized(R.string.settings_whatsnew_entry_composer_keyboard_morph_title),
        symbol = "keyboard",
        summary = localized(R.string.settings_whatsnew_entry_composer_keyboard_morph_summary),
    )
