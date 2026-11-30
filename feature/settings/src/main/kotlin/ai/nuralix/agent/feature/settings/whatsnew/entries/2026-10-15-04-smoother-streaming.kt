package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.smootherStreaming: WhatsNewEntry
    get() = smaller(
        id = "smoother-streaming",
        day = "2026-10-15",
        title = localized(R.string.settings_whatsnew_entry_smoother_streaming_title),
        symbol = "text.line.last.and.arrowtriangle.forward",
        summary = localized(R.string.settings_whatsnew_entry_smoother_streaming_summary),
    )
