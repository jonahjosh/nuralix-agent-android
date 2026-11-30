package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.smoothLinkPreviewArrival: WhatsNewEntry
    get() = smaller(
        id = "smooth-link-preview-arrival",
        day = "2026-10-20",
        title = localized(R.string.settings_whatsnew_entry_smooth_link_preview_arrival_title),
        symbol = "link",
        summary = localized(R.string.settings_whatsnew_entry_smooth_link_preview_arrival_summary),
    )
