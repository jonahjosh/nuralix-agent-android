package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.stuckTouchRecovery: WhatsNewEntry
    get() = smaller(
        id = "stuck-touch-recovery",
        day = "2026-11-05",
        title = localized(R.string.settings_whatsnew_entry_stuck_touch_recovery_title),
        symbol = "hand.point.up.left",
        summary = localized(R.string.settings_whatsnew_entry_stuck_touch_recovery_summary),
    )
