package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.wispCallSounds: WhatsNewEntry
    get() = smaller(
        id = "wisp-call-sounds",
        day = "2026-10-30",
        title = localized(R.string.settings_whatsnew_entry_wisp_call_sounds_title),
        symbol = "speaker.wave.2",
        summary = localized(R.string.settings_whatsnew_entry_wisp_call_sounds_summary),
        tryIt = Destination.Open(SettingsDestination.Voice),
    )
