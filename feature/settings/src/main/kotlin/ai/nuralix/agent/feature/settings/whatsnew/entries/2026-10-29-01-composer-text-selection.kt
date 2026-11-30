package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.composerTextSelection: WhatsNewEntry
    get() = smaller(
        id = "composer-text-selection",
        day = "2026-10-29",
        title = localized(R.string.settings_whatsnew_entry_composer_text_selection_title),
        symbol = "character.cursor.ibeam",
        summary = localized(R.string.settings_whatsnew_entry_composer_text_selection_summary),
    )
