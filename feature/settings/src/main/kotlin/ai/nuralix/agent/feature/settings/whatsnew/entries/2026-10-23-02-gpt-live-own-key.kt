package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.gptLiveOwnKey: WhatsNewEntry
    get() = smaller(
        id = "gpt-live-own-key",
        day = "2026-10-23",
        title = localized(R.string.settings_whatsnew_entry_gpt_live_own_key_title),
        symbol = "key",
        summary = localized(R.string.settings_whatsnew_entry_gpt_live_own_key_summary),
    )
