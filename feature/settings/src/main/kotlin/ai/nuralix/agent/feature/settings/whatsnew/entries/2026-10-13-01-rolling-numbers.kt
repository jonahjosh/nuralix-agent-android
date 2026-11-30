package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.rollingNumbers: WhatsNewEntry
    get() = smaller(
        id = "rolling-numbers",
        day = "2026-10-13",
        title = localized(R.string.settings_whatsnew_entry_rolling_numbers_title),
        symbol = "number",
        summary = localized(R.string.settings_whatsnew_entry_rolling_numbers_summary),
    )
