package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.sessionLiveActivity: WhatsNewEntry
    get() = smaller(
        id = "session-live-activity",
        day = "2026-10-24",
        title = localized(R.string.settings_whatsnew_entry_session_live_activity_title),
        symbol = "platter.filled.top.iphone",
        summary = localized(R.string.settings_whatsnew_entry_session_live_activity_summary),
        tryIt = Destination.Open(SettingsDestination.Experiment("session-live-activity")),
    )
