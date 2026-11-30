package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.firstRunPairingFixes: WhatsNewEntry
    get() = smaller(
        id = "first-run-pairing-fixes",
        day = "2026-10-21",
        title = localized(R.string.settings_whatsnew_entry_first_run_pairing_fixes_title),
        symbol = "qrcode.viewfinder",
        summary = localized(R.string.settings_whatsnew_entry_first_run_pairing_fixes_summary),
    )
