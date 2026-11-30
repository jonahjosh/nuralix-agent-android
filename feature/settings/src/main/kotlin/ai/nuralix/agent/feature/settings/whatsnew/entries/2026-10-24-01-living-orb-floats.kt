package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.livingOrbFloats: WhatsNewEntry
    get() = smaller(
        id = "living-orb-floats",
        day = "2026-10-24",
        title = localized(R.string.settings_whatsnew_entry_living_orb_floats_title),
        symbol = "circle.hexagongrid",
        summary = localized(R.string.settings_whatsnew_entry_living_orb_floats_summary),
    )
