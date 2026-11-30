package ai.nuralix.agent.server.testing

import ai.nuralix.agent.server.OpenCodeServerEvent
import ai.nuralix.agent.server.model.OpenCodeRunMessagesPage

/**
 * `:server`'s internal wire decoders for other modules' tests. The decoders stay `internal` to
 * `:server`; only tests reach them, through here.
 */
object WireDecoders {
    /** One `/run/messages` page body, oldest message first. */
    fun decodeRunMessages(data: ByteArray): OpenCodeRunMessagesPage = ai.nuralix.agent.server.live.decodeRunMessages(data)

    /** One SSE `data:` payload: null for a frame the app ignores. */
    fun decodeStreamFrame(text: String): OpenCodeServerEvent? = ai.nuralix.agent.server.live.decodeStreamFrame(text)
}
