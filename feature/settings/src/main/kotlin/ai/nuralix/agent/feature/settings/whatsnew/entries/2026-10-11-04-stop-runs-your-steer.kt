package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.stopRunsYourSteer: WhatsNewEntry
    get() = feature(
        id = "stop-runs-your-steer",
        day = "2026-10-11",
        title = localized(R.string.settings_whatsnew_entry_stop_runs_your_steer_title),
        symbol = "arrow.turn.up.right",
        tint = Tint.indigo,
        summary = localized(R.string.settings_whatsnew_entry_stop_runs_your_steer_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_stop_runs_your_steer_detail_1),
            localized(R.string.settings_whatsnew_entry_stop_runs_your_steer_detail_2),
            localized(R.string.settings_whatsnew_entry_stop_runs_your_steer_detail_3),
        ),
        example = localized(R.string.settings_whatsnew_entry_stop_runs_your_steer_example),
    )
