package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.quoteReplies: WhatsNewEntry
    get() = smaller(
        id = "quote-replies",
        day = "2026-10-18",
        title = localized(R.string.settings_whatsnew_entry_quote_replies_title),
        symbol = "text.quote",
        summary = localized(R.string.settings_whatsnew_entry_quote_replies_summary),
    )
