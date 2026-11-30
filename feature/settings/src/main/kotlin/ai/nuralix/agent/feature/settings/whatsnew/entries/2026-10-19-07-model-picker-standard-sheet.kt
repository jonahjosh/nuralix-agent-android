package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.modelPickerStandardSheet: WhatsNewEntry
    get() = smaller(
        id = "model-picker-standard-sheet",
        day = "2026-10-19",
        title = localized(R.string.settings_whatsnew_entry_model_picker_standard_sheet_title),
        symbol = "cpu",
        summary = localized(R.string.settings_whatsnew_entry_model_picker_standard_sheet_summary),
        tryIt = Destination.Open(SettingsDestination.Experimental),
    )
