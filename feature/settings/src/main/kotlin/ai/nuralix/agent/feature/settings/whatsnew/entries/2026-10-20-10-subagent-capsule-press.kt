package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.subagentCapsulePress: WhatsNewEntry
    get() = smaller(
        id = "subagent-capsule-press",
        day = "2026-10-20",
        title = localized(R.string.settings_whatsnew_entry_subagent_capsule_press_title),
        symbol = "capsule",
        summary = localized(R.string.settings_whatsnew_entry_subagent_capsule_press_summary),
    )
