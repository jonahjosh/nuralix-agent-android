package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.firstPairingReadySession: WhatsNewEntry
    get() = smaller(
        id = "first-pairing-ready-session",
        day = "2026-10-28",
        title = localized(R.string.settings_whatsnew_entry_first_pairing_ready_session_title),
        symbol = "checkmark.seal",
        summary = localized(R.string.settings_whatsnew_entry_first_pairing_ready_session_summary),
    )
