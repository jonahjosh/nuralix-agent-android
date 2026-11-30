package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.siriShortcutsSpotlight: WhatsNewEntry
    get() = feature(
        id = "siri-shortcuts-spotlight",
        day = "2026-10-08",
        title = localized(R.string.settings_whatsnew_entry_siri_shortcuts_spotlight_title),
        symbol = "square.grid.2x2",
        tint = Tint.purple,
        summary = localized(R.string.settings_whatsnew_entry_siri_shortcuts_spotlight_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_siri_shortcuts_spotlight_detail_1),
        ),
        example = localized(R.string.settings_whatsnew_entry_siri_shortcuts_spotlight_example),
    )
