package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.fullscreenViewer: WhatsNewEntry
    get() = feature(
        id = "fullscreen-viewer",
        day = "2026-11-14",
        title = localized(R.string.settings_whatsnew_entry_fullscreen_viewer_title),
        symbol = "photo.on.rectangle",
        tint = Tint.blue,
        summary = localized(R.string.settings_whatsnew_entry_fullscreen_viewer_summary),
        details = listOf(localized(R.string.settings_whatsnew_entry_fullscreen_viewer_detail_1)),
        example = localized(R.string.settings_whatsnew_entry_fullscreen_viewer_example),
    )
