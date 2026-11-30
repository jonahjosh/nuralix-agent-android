package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.livingOrbConnectMotion: WhatsNewEntry
    get() = smaller(
        id = "living-orb-connect-motion",
        day = "2026-10-26",
        title = localized(R.string.settings_whatsnew_entry_living_orb_connect_motion_title),
        symbol = "phone.connection",
        summary = localized(R.string.settings_whatsnew_entry_living_orb_connect_motion_summary),
    )
