package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.welcomePairingCopy: WhatsNewEntry
    get() = smaller(
        id = "welcome-pairing-copy",
        day = "2026-10-21",
        title = localized(R.string.settings_whatsnew_entry_welcome_pairing_copy_title),
        symbol = "laptopcomputer.and.iphone",
        summary = localized(R.string.settings_whatsnew_entry_welcome_pairing_copy_summary),
    )
