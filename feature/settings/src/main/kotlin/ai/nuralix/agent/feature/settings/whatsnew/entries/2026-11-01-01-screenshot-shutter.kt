package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Audience
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.screenshotShutter: WhatsNewEntry
    get() = feature(
        id = "screenshot-shutter",
        day = "2026-11-01",
        audience = Audience.developer,
        title = localized(R.string.settings_whatsnew_entry_screenshot_shutter_title),
        symbol = "camera.shutter.button",
        tint = Tint.gray,
        summary = localized(R.string.settings_whatsnew_entry_screenshot_shutter_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_screenshot_shutter_detail_1),
            localized(R.string.settings_whatsnew_entry_screenshot_shutter_detail_2),
            localized(R.string.settings_whatsnew_entry_screenshot_shutter_detail_3),
        ),
        example = localized(R.string.settings_whatsnew_entry_screenshot_shutter_example),
    )
