package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.autocompleteFastScroll: WhatsNewEntry
    get() = smaller(
        id = "autocomplete-fast-scroll",
        day = "2026-10-19",
        title = localized(R.string.settings_whatsnew_entry_autocomplete_fast_scroll_title),
        symbol = "at",
        summary = localized(R.string.settings_whatsnew_entry_autocomplete_fast_scroll_summary),
    )
