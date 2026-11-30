package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.draftsStayPut: WhatsNewEntry
    get() = smaller(
        id = "drafts-stay-put",
        day = "2026-10-17",
        title = localized(R.string.settings_whatsnew_entry_drafts_stay_put_title),
        symbol = "square.and.pencil",
        summary = localized(R.string.settings_whatsnew_entry_drafts_stay_put_summary),
    )
