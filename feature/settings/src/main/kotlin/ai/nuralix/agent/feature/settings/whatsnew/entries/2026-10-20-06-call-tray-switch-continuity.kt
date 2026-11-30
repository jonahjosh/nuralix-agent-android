package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.callTraySwitchContinuity: WhatsNewEntry
    get() = smaller(
        id = "call-tray-switch-continuity",
        day = "2026-10-20",
        title = localized(R.string.settings_whatsnew_entry_call_tray_switch_continuity_title),
        symbol = "waveform",
        summary = localized(R.string.settings_whatsnew_entry_call_tray_switch_continuity_summary),
    )
