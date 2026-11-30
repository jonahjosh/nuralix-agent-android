package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.feature
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Destination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.SettingsDestination
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Tint
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.serverVoice: WhatsNewEntry
    get() = feature(
        id = "server-voice",
        day = "2026-11-07",
        title = localized(R.string.settings_whatsnew_entry_server_voice_title),
        symbol = "waveform",
        tint = Tint.green,
        summary = localized(R.string.settings_whatsnew_entry_server_voice_summary),
        details = listOf(
            localized(R.string.settings_whatsnew_entry_server_voice_detail_1),
            localized(R.string.settings_whatsnew_entry_server_voice_detail_2),
            localized(R.string.settings_whatsnew_entry_server_voice_detail_3),
            localized(R.string.settings_whatsnew_entry_server_voice_detail_4),
        ),
        example = localized(R.string.settings_whatsnew_entry_server_voice_example),
        tryIt = Destination.Open(SettingsDestination.Voice),
    )
