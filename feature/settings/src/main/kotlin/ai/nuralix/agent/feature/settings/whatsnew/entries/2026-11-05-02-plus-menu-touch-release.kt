package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.plusMenuTouchRelease: WhatsNewEntry
    get() = smaller(
        id = "plus-menu-touch-release",
        day = "2026-11-05",
        title = localized(R.string.settings_whatsnew_entry_plus_menu_touch_release_title),
        symbol = "hand.draw",
        summary = localized(R.string.settings_whatsnew_entry_plus_menu_touch_release_summary),
    )
