package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.everyRunningSubagent: WhatsNewEntry
    get() = smaller(
        id = "every-running-subagent",
        day = "2026-10-17",
        title = localized(R.string.settings_whatsnew_entry_every_running_subagent_title),
        symbol = "person.2",
        summary = localized(R.string.settings_whatsnew_entry_every_running_subagent_summary),
    )
