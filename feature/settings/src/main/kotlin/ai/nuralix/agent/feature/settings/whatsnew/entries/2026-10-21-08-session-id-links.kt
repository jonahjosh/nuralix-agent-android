package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.sessionIdLinks: WhatsNewEntry
    get() = feature(
        id = "session-id-links",
        day = "2026-10-21",
        title = localized(R.string.settings_whatsnew_entry_session_id_links_title),
        symbol = "link",
        tint = Tint.blue,
        summary = localized(R.string.settings_whatsnew_entry_session_id_links_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_session_id_links_detail_1),
            localized(R.string.settings_whatsnew_entry_session_id_links_detail_2),
            localized(R.string.settings_whatsnew_entry_session_id_links_detail_3),
        ),
        example = localized(R.string.settings_whatsnew_entry_session_id_links_example),
        tryIt = Destination.Prompt(localized(R.string.settings_whatsnew_entry_session_id_links_prompt)),
    )
