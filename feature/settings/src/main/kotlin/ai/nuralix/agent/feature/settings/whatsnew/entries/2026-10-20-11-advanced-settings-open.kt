package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.advancedSettingsOpen: WhatsNewEntry
    get() = smaller(
        id = "advanced-settings-open",
        day = "2026-10-20",
        title = localized(R.string.settings_whatsnew_entry_advanced_settings_open_title),
        symbol = "flask",
        summary = localized(R.string.settings_whatsnew_entry_advanced_settings_open_summary),
        tryIt = Destination.Open(SettingsDestination.Experimental),
    )
