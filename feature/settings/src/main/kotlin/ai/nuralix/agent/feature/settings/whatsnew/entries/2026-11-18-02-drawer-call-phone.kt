package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.drawerCallPhone: WhatsNewEntry
    get() = smaller(
        id = "drawer-call-phone",
        day = "2026-11-18",
        title = localized(R.string.settings_whatsnew_entry_drawer_call_phone_title),
        symbol = "phone.fill",
        summary = localized(R.string.settings_whatsnew_entry_drawer_call_phone_summary),
    )
