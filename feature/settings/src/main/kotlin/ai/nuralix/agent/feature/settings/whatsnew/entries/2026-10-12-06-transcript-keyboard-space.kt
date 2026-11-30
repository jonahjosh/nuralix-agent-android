package ai.nuralix.agent.feature.settings.whatsnew.entries

import ai.nuralix.agent.core.strings.localized
import ai.nuralix.agent.feature.settings.R
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewEntry.Companion.smaller
import ai.nuralix.agent.feature.settings.whatsnew.WhatsNewShipped

internal val WhatsNewShipped.transcriptKeyboardSpace: WhatsNewEntry
    get() = smaller(
        id = "transcript-keyboard-space",
        day = "2026-10-12",
        title = localized(R.string.settings_whatsnew_entry_transcript_keyboard_space_title),
        symbol = "keyboard.chevron.compact.down",
        summary = localized(R.string.settings_whatsnew_entry_transcript_keyboard_space_summary),
    )
