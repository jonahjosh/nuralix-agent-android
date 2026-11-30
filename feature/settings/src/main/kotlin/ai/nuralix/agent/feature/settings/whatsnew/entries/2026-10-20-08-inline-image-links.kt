package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.inlineImageLinks: WhatsNewEntry
    get() = smaller(
        id = "inline-image-links",
        day = "2026-10-20",
        title = localized(R.string.settings_whatsnew_entry_inline_image_links_title),
        symbol = "photo",
        summary = localized(R.string.settings_whatsnew_entry_inline_image_links_summary),
    )
