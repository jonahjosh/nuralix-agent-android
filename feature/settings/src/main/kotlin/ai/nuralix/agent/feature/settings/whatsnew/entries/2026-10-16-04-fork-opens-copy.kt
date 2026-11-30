package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.forkOpensCopy: WhatsNewEntry
    get() = smaller(
        id = "fork-opens-copy",
        day = "2026-10-16",
        title = localized(R.string.settings_whatsnew_entry_fork_opens_copy_title),
        symbol = "arrow.triangle.branch",
        summary = localized(R.string.settings_whatsnew_entry_fork_opens_copy_summary),
    )
