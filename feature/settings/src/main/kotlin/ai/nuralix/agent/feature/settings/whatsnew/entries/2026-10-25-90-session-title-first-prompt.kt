package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.sessionTitleFirstPrompt: WhatsNewEntry
    get() = smaller(
        id = "session-title-first-prompt",
        day = "2026-10-25",
        title = localized(R.string.settings_whatsnew_entry_session_title_first_prompt_title),
        symbol = "text.quote",
        summary = localized(R.string.settings_whatsnew_entry_session_title_first_prompt_summary),
    )
