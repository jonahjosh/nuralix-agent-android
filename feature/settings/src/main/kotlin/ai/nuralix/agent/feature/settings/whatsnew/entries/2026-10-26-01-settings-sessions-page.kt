package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.settingsSessionsPage: WhatsNewEntry
    get() = smaller(
        id = "settings-sessions-page",
        day = "2026-10-26",
        title = localized(R.string.settings_whatsnew_entry_settings_sessions_page_title),
        symbol = "bubble.left.fill",
        summary = localized(R.string.settings_whatsnew_entry_settings_sessions_page_summary),
        tryIt = Destination.Open(SettingsDestination.Sessions),
    )
