package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.composerEditingCaret: WhatsNewEntry
    get() = smaller(
        id = "composer-editing-caret",
        day = "2026-11-04",
        title = localized(R.string.settings_whatsnew_entry_composer_editing_caret_title),
        symbol = "text.cursor",
        summary = localized(R.string.settings_whatsnew_entry_composer_editing_caret_summary),
    )
