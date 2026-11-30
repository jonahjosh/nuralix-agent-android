package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Audience
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.tuningGlassTapTargets: WhatsNewEntry
    get() = feature(
        id = "tuning-glass-tap-targets",
        day = "2026-10-20",
        audience = Audience.developer,
        title = localized(R.string.settings_whatsnew_entry_tuning_glass_tap_targets_title),
        symbol = "slider.horizontal.3",
        tint = Tint.gray,
        summary = localized(R.string.settings_whatsnew_entry_tuning_glass_tap_targets_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_tuning_glass_tap_targets_detail_1),
        ),
        example = localized(R.string.settings_whatsnew_entry_tuning_glass_tap_targets_example),
    )
