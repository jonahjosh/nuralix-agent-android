package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.projectIconsCurrentDiscovery: WhatsNewEntry
    get() = smaller(
        id = "project-icons-current-discovery",
        day = "2026-10-22",
        title = localized(R.string.settings_whatsnew_entry_project_icons_current_discovery_title),
        symbol = "app",
        summary = localized(R.string.settings_whatsnew_entry_project_icons_current_discovery_summary),
    )
