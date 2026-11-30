package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.steadierRoundTrip: WhatsNewEntry
    get() = smaller(
        id = "steadier-round-trip",
        day = "2026-10-27",
        title = localized(R.string.settings_whatsnew_entry_steadier_round_trip_title),
        symbol = "waveform.path.ecg",
        summary = localized(R.string.settings_whatsnew_entry_steadier_round_trip_summary),
    )
