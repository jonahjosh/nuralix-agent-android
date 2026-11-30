package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.loadingTouchRecovery: WhatsNewEntry
    get() = smaller(
        id = "loading-touch-recovery",
        day = "2026-11-04",
        title = localized(R.string.settings_whatsnew_entry_loading_touch_recovery_title),
        symbol = "hand.draw",
        summary = localized(R.string.settings_whatsnew_entry_loading_touch_recovery_summary),
    )
