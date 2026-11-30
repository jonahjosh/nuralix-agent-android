package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.settingsGroupedByPurpose: WhatsNewEntry
    get() = smaller(
        id = "settings-grouped-by-purpose",
        day = "2026-10-14",
        title = localized(R.string.settings_whatsnew_entry_settings_grouped_by_purpose_title),
        symbol = "gearshape",
        summary = localized(R.string.settings_whatsnew_entry_settings_grouped_by_purpose_summary),
    )
