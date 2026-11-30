package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.browserPushIn: WhatsNewEntry
    get() = smaller(
        id = "browser-push-in",
        day = "2026-10-12",
        title = localized(R.string.settings_whatsnew_entry_browser_push_in_title),
        symbol = "safari",
        summary = localized(R.string.settings_whatsnew_entry_browser_push_in_summary),
        tryIt = Destination.Open(SettingsDestination.Experiment("in-app-browser")),
    )
