package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.drawerTitleFade: WhatsNewEntry
    get() = smaller(
        id = "drawer-title-fade",
        day = "2026-10-21",
        title = localized(R.string.settings_whatsnew_entry_drawer_title_fade_title),
        symbol = "text.alignleft",
        summary = localized(R.string.settings_whatsnew_entry_drawer_title_fade_summary),
    )
