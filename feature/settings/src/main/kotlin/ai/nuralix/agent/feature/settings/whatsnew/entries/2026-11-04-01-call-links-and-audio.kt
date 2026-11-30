package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.callLinksAndAudio: WhatsNewEntry
    get() = feature(
        id = "call-links-and-audio",
        day = "2026-11-04",
        title = localized(R.string.settings_whatsnew_entry_call_links_and_audio_title),
        symbol = "checkmark.seal.fill",
        tint = Tint.green,
        summary = localized(R.string.settings_whatsnew_entry_call_links_and_audio_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_call_links_and_audio_detail_1),
            localized(R.string.settings_whatsnew_entry_call_links_and_audio_detail_2),
        ),
        example = localized(R.string.settings_whatsnew_entry_call_links_and_audio_example),
    )
