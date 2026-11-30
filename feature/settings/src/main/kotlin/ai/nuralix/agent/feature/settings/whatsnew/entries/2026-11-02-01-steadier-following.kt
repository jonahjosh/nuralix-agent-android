package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.steadierFollowing: WhatsNewEntry
    get() = smaller(
        id = "steadier-following",
        day = "2026-11-02",
        title = localized(R.string.settings_whatsnew_entry_steadier_following_title),
        symbol = "arrow.down.to.line",
        summary = localized(R.string.settings_whatsnew_entry_steadier_following_summary),
    )
