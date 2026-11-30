package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.pairFromAnywhere: WhatsNewEntry
    get() = feature(
        id = "pair-from-anywhere",
        day = "2026-10-08",
        title = localized(R.string.settings_whatsnew_entry_pair_from_anywhere_title),
        symbol = "qrcode",
        tint = Tint.gray,
        summary = localized(R.string.settings_whatsnew_entry_pair_from_anywhere_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_pair_from_anywhere_detail_1),
        ),
        example = localized(R.string.settings_whatsnew_entry_pair_from_anywhere_example),
        tryIt = Destination.servers,
    )
