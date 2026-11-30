package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.projectIconsDefault: WhatsNewEntry
    get() = smaller(
        id = "project-icons-default",
        day = "2026-10-26",
        title = localized(R.string.settings_whatsnew_entry_project_icons_default_title),
        symbol = "app",
        summary = localized(R.string.settings_whatsnew_entry_project_icons_default_summary),
    )
