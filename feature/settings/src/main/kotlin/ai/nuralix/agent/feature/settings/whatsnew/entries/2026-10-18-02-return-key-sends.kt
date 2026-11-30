package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.returnKeySends: WhatsNewEntry
    get() = smaller(
        id = "return-key-sends",
        day = "2026-10-18",
        title = localized(R.string.settings_whatsnew_entry_return_key_sends_title),
        symbol = "return",
        summary = localized(R.string.settings_whatsnew_entry_return_key_sends_summary),
        tryIt = Destination.Open(SettingsDestination.Sessions),
    )
