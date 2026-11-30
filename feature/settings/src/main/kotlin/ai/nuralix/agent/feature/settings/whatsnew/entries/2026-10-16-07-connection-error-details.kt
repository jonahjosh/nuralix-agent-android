package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.connectionErrorDetails: WhatsNewEntry
    get() = smaller(
        id = "connection-error-details",
        day = "2026-10-16",
        title = localized(R.string.settings_whatsnew_entry_connection_error_details_title),
        symbol = "network",
        summary = localized(R.string.settings_whatsnew_entry_connection_error_details_summary),
    )
