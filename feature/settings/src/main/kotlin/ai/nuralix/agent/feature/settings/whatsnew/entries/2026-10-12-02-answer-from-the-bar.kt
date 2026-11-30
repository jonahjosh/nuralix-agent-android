package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.answerFromTheBar: WhatsNewEntry
    get() = feature(
        id = "answer-from-the-bar",
        day = "2026-10-12",
        title = localized(R.string.settings_whatsnew_entry_answer_from_the_bar_title),
        symbol = "checklist",
        tint = Tint.green,
        summary = localized(R.string.settings_whatsnew_entry_answer_from_the_bar_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_answer_from_the_bar_detail_1),
            localized(R.string.settings_whatsnew_entry_answer_from_the_bar_detail_2),
            localized(R.string.settings_whatsnew_entry_answer_from_the_bar_detail_3),
        ),
        example = localized(R.string.settings_whatsnew_entry_answer_from_the_bar_example),
    )
