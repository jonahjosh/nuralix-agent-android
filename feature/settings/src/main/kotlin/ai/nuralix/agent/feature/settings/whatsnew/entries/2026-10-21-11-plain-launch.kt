package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.plainLaunch: WhatsNewEntry
    get() = smaller(
        id = "plain-launch",
        day = "2026-10-21",
        title = localized(R.string.settings_whatsnew_entry_plain_launch_title),
        symbol = "bolt",
        summary = localized(R.string.settings_whatsnew_entry_plain_launch_summary),
    )
