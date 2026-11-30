package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.pairOpensDrawer: WhatsNewEntry
    get() = smaller(
        id = "pair-opens-drawer",
        day = "2026-10-23",
        title = localized(R.string.settings_whatsnew_entry_pair_opens_drawer_title),
        symbol = "desktopcomputer",
        summary = localized(R.string.settings_whatsnew_entry_pair_opens_drawer_summary),
    )
