package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.shellGlyph: WhatsNewEntry
    get() = smaller(
        id = "shell-glyph",
        day = "2026-10-09",
        title = localized(R.string.settings_whatsnew_entry_shell_glyph_title),
        symbol = "apple.terminal",
        summary = localized(R.string.settings_whatsnew_entry_shell_glyph_summary),
    )
