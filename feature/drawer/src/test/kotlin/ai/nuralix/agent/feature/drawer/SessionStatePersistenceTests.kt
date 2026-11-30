package ai.nuralix.agent.feature.drawer

import ai.nuralix.agent.core.dependencies.DependencyValues
import ai.nuralix.agent.core.testing.TestIsolationRule
import ai.nuralix.agent.feature.composer.ComposerPersistence
import ai.nuralix.agent.feature.composer.PersistedSessionState
import ai.nuralix.agent.feature.composer.modelpicker.ModelDisplayNames
import ai.nuralix.agent.feature.drawer.HomeFeatureTestSupport.homeTest
import ai.nuralix.agent.feature.session.SessionFeature
import ai.nuralix.agent.server.OpenCodeServer
import ai.nuralix.agent.server.model.OpenCodeHomeSnapshot
import ai.nuralix.agent.server.model.OpenCodeModel
import ai.nuralix.agent.server.model.OpenCodeModelCatalog
import ai.nuralix.agent.server.model.OpenCodeModelRef
import ai.nuralix.agent.server.model.OpenCodeSession
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import java.time.Instant
import kotlin.time.Duration.Companion.seconds

/**
 * Home's half: a relaunched session keeps its waiting model pick, unless the server no longer
 * offers it.
 */
class SessionStatePersistenceTests {
    @get:Rule val isolation = TestIsolationRule()

    private val server = OpenCodeServer(url = "https://state.example", username = "", password = "")
    private val session = OpenCodeSession(id = "ses_state", serverTitle = "State", projectID = "proj", directory = "/tmp/state", updatedAt = Instant.EPOCH)
    private val pick = OpenCodeModelRef(id = "picked", providerID = "example")

    private fun <R> with(persistence: ComposerPersistence, block: () -> R): R =
        DependencyValues.withValues(DependencyValues.current.update { this[ComposerPersistence] = persistence }, block)

    @Test fun aRelaunchedSessionKeepsItsWaitingModelPick() = homeTest { h ->
        val persistence = ComposerPersistence.inMemory(debounce = 60.seconds)
        persistence.scheduleSessionState(server.persistenceID, session.id, PersistedSessionState.Update(pendingModel = pick, requests = null))
        val home = h.state { HomeFeature.State(server, OpenCodeHomeSnapshot(emptyList(), listOf(session), emptySet())) }
        val detail = h.state { home.makeDetail(session, cachedItems = emptyList()).second }
        val restored = h.state { with(persistence) { home.restoringPersistedPick(detail) } }
        assertEquals(pick, restored.pendingModel)
    }

    @Test fun aRestoredPickTheServerNoLongerOffersFallsBackToTheSessionsModel() = homeTest { h ->
        val sessionModel = OpenCodeModel(modelID = "session-model", providerID = "example", name = "Session")
        val modelled = session.copy(model = sessionModel.ref)
        val persistence = ComposerPersistence.inMemory(debounce = 60.seconds)
        persistence.scheduleSessionState(server.persistenceID, session.id, PersistedSessionState.Update(pendingModel = pick, requests = null))
        val home = h.state { HomeFeature.State(server, OpenCodeHomeSnapshot(emptyList(), listOf(modelled), emptySet())) }
        var detail = h.state { home.makeDetail(modelled, cachedItems = emptyList()).second }
        // Already listed without it: the pick isn't restored.
        detail = detail.copy(models = listOf(sessionModel))
        detail = h.state { with(persistence) { home.restoringPersistedPick(detail) } }
        assertNull(detail.pendingModel)

        // Restored before the list loaded, a refresh without it drops it.
        detail = detail.copy(models = emptyList(), isLoadingModels = false)
        detail = h.state { with(persistence) { home.restoringPersistedPick(detail) } }
        assertEquals(pick, detail.pendingModel)
        val store = h.sessionStore(detail) { this[ComposerPersistence] = persistence }
        store.send(SessionFeature.Action.ModelsResponse(Result.success(OpenCodeModelCatalog(listOf(sessionModel), sessionModel)))) {
            it.copy(models = listOf(sessionModel), pendingModel = null, currentModel = sessionModel.ref)
        }
        assertEquals(ModelDisplayNames(listOf(sessionModel)), store.state.modelDisplayNamesByServer.value[server.persistenceID])
        assertNull(persistence.loadSessionState(server.persistenceID, session.id))
    }
}
