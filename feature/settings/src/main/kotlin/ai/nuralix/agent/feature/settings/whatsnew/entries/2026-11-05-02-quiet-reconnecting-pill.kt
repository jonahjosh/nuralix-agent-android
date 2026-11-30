package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.quietReconnectingPill: WhatsNewEntry
    get() = smaller(
        id = "quiet-reconnecting-pill",
        day = "2026-11-05",
        title = localized(R.string.settings_whatsnew_entry_quiet_reconnecting_pill_title),
        symbol = "arrow.triangle.2.circlepath",
        summary = localized(R.string.settings_whatsnew_entry_quiet_reconnecting_pill_summary),
    )
