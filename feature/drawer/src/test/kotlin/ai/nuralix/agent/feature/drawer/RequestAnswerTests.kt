package ai.nuralix.agent.feature.drawer

import ai.nuralix.agent.core.dependencies.Clock
import ai.nuralix.agent.core.dependencies.DateClient
import ai.nuralix.agent.core.dependencies.ImmediateClock
import ai.nuralix.agent.core.dependencies.UuidClient
import ai.nuralix.agent.core.sharing.shared
import ai.nuralix.agent.core.testing.TestIsolationRule
import ai.nuralix.agent.feature.drawer.HomeFeatureTestSupport.detail
import ai.nuralix.agent.feature.drawer.HomeFeatureTestSupport.homeTest
import ai.nuralix.agent.feature.drawer.VoiceHomeTestSupport.copy
import ai.nuralix.agent.feature.drawer.VoiceHomeTestSupport.voice
import ai.nuralix.agent.feature.drawer.VoiceHomeTestSupport.voiceCall
import ai.nuralix.agent.feature.session.SessionFeature
import ai.nuralix.agent.feature.session.beginAnswering
import ai.nuralix.agent.feature.session.callOwnsAudio
import ai.nuralix.agent.feature.session.formRequests
import ai.nuralix.agent.feature.session.from
import ai.nuralix.agent.feature.session.isAnsweringRequest
import ai.nuralix.agent.feature.session.noteOpening
import ai.nuralix.agent.feature.session.parkedComposer
import ai.nuralix.agent.feature.session.permissionRequests
import ai.nuralix.agent.feature.session.questionPageIndices
import ai.nuralix.agent.feature.session.updateRequestDock
import ai.nuralix.agent.feature.session.wantsRequestDock
import ai.nuralix.agent.feature.session.withFormAnswers
import ai.nuralix.agent.feature.session.withFormRequests
import ai.nuralix.agent.feature.session.withQuestionPageIndices
import ai.nuralix.agent.feature.session.withRequestArrivalsAreLive
import ai.nuralix.agent.feature.voice.VoiceFeature
import ai.nuralix.agent.feature.voice.VoiceSessionBoardClient
import ai.nuralix.agent.feature.voice.VoiceSharedKeys
import ai.nuralix.agent.feature.voice.VoiceTranscriptRecord
import ai.nuralix.agent.server.OpenCodeClient
import ai.nuralix.agent.server.OpenCodeServer
import ai.nuralix.agent.server.model.OpenCodeFormRequest
import ai.nuralix.agent.server.model.OpenCodeHomeSnapshot
import ai.nuralix.agent.server.model.OpenCodePendingRequests
import ai.nuralix.agent.server.model.OpenCodePermissionRequest
import ai.nuralix.agent.server.model.OpenCodeSession
import java.time.Instant
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class RequestAnswerTests {
    @get:Rule val isolation = TestIsolationRule()

    private val session = OpenCodeSession(id = "ses_answer", serverTitle = "Answer", projectID = "proj", directory = "/tmp/answer", updatedAt = Instant.now())

    private fun SessionFeature.State.withPermissions(permissions: List<OpenCodePermissionRequest>): SessionFeature.State =
        copy(requestDock = requestDock.copy(permissionRequests = permissions))

    @Test
    fun aSubagentsFoldedQuestionStaysFoldedWhenOpened() = homeTest { h ->
        val server = OpenCodeServer(url = "https://stack.example", username = "", password = "")
        val root = OpenCodeSession(id = "root", serverTitle = "root", projectID = "project", directory = "/project", updatedAt = Instant.ofEpochSecond(10), parentID = null)
        val child = OpenCodeSession(id = "child", serverTitle = "child", projectID = "project", directory = "/project", updatedAt = Instant.ofEpochSecond(20), parentID = "root")
        val question = Json { ignoreUnknownKeys = true }.decodeFromString(
            OpenCodeFormRequest.serializer(),
            """{"id":"frm_child","sessionID":"child","title":"Questions","metadata":{"kind":"question"},"fields":[{"key":"q0","type":"string","title":"A","options":[{"value":"x","label":"x"}]},{"key":"q1","type":"string","title":"B","options":[{"value":"y","label":"y"}]}]}""",
        )
        val pushed = h.state {
            HomeFeature.State(server, OpenCodeHomeSnapshot(projects = emptyList(), sessions = listOf(root, child), activeSessionIDs = emptySet()))
                .openingDetail(root, cachedItems = emptyList())
                .updatingDetail { detail ->
                    detail.copy(familySessions = listOf(root, child))
                        .withFormRequests(listOf(question))
                        .withFormAnswers(mapOf(question.id to question.defaultAnswers))
                        .withQuestionPageIndices(mapOf(question.id to 1))
                        .updateRequestDock { it.copy(collapsedRequestIDs = setOf(question.id)) }
                }
                .pushingSubagent(child)
        }
        val detail = pushed.subagentStack.last()
        assertEquals(listOf(question.id), detail.formRequests.map { it.id })
        assertEquals(setOf(question.id), detail.requestDock.collapsedRequestIDs)
        assertEquals(mapOf(question.id to 1), detail.questionPageIndices)
    }
}
