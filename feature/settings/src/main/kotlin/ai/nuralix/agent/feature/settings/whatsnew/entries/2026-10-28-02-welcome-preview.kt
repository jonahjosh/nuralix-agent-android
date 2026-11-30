package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.welcomePreview: WhatsNewEntry
    get() = smaller(
        id = "welcome-preview",
        day = "2026-10-28",
        title = localized(R.string.settings_whatsnew_entry_welcome_preview_title),
        symbol = "hand.wave",
        summary = localized(R.string.settings_whatsnew_entry_welcome_preview_summary),
    )
