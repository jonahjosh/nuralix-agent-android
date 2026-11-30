package ai.nuralix.agent.server

import ai.nuralix.agent.core.dependencies.Clock
import ai.nuralix.agent.core.dependencies.DependencyKey
import ai.nuralix.agent.core.dependencies.dependency
import ai.nuralix.agent.server.live.MarkdownImageCache
import ai.nuralix.agent.server.live.markdownImageCacheKey
import ai.nuralix.agent.server.live.requestActiveSessionParents
import ai.nuralix.agent.server.live.requestAgents
import ai.nuralix.agent.server.live.requestArchiveSession
import ai.nuralix.agent.server.live.requestArchivedSessions
import ai.nuralix.agent.server.live.requestAssistantReply
import ai.nuralix.agent.server.live.requestCancelForm
import ai.nuralix.agent.server.live.requestCancelIntegrationOAuth
import ai.nuralix.agent.server.live.requestCancelPendingInput
import ai.nuralix.agent.server.live.requestClearRevert
import ai.nuralix.agent.server.live.requestCommands
import ai.nuralix.agent.server.live.requestCompactSession
import ai.nuralix.agent.server.live.requestCompleteIntegrationOAuth
import ai.nuralix.agent.server.live.requestContextUsage
import ai.nuralix.agent.server.live.requestCreateSession
import ai.nuralix.agent.server.live.requestDeleteSession
import ai.nuralix.agent.server.live.requestExportSession
import ai.nuralix.agent.server.live.requestFamilyPendingRequests
import ai.nuralix.agent.server.live.requestFindFiles
import ai.nuralix.agent.server.live.requestForkSession
import ai.nuralix.agent.server.live.requestGetSession
import ai.nuralix.agent.server.live.requestHealth
import ai.nuralix.agent.server.live.requestHistoryPage
import ai.nuralix.agent.server.live.requestHomeAttentionSharingWindows
import ai.nuralix.agent.server.live.requestHomeSnapshotSharingWindows
import ai.nuralix.agent.server.live.requestIntegrationOAuthStatus
import ai.nuralix.agent.server.live.requestInterrupt
import ai.nuralix.agent.server.live.requestIsSessionActive
import ai.nuralix.agent.server.live.requestListDirectory
import ai.nuralix.agent.server.live.requestMarkdownImage
import ai.nuralix.agent.server.live.requestMentionSessions
import ai.nuralix.agent.server.live.requestMessage
import ai.nuralix.agent.server.live.requestModelCatalog
import ai.nuralix.agent.server.live.requestMoveSession
import ai.nuralix.agent.server.live.requestMoveToBackground
import ai.nuralix.agent.server.live.requestPendingInputs
import ai.nuralix.agent.server.live.requestPrimaryAgents
import ai.nuralix.agent.server.live.requestRedeemPairing
import ai.nuralix.agent.server.live.requestRenameSession
import ai.nuralix.agent.server.live.requestReplyForm
import ai.nuralix.agent.server.live.requestOffersPush
import ai.nuralix.agent.server.live.requestRegisterPushDevice
import ai.nuralix.agent.server.live.requestRemovePushDevice
import ai.nuralix.agent.server.live.requestReplyPermission
import ai.nuralix.agent.server.live.requestRunMessages
import ai.nuralix.agent.server.live.requestRunReply
import ai.nuralix.agent.server.live.requestRunningShells
import ai.nuralix.agent.server.live.requestSearchSessions
import ai.nuralix.agent.server.live.requestSessionPage
import ai.nuralix.agent.server.live.requestSendCommand
import ai.nuralix.agent.server.live.requestSendDeliveredPrompt
import ai.nuralix.agent.server.live.requestSendPrompt
import ai.nuralix.agent.server.live.requestServerCapabilities
import ai.nuralix.agent.server.live.requestSessionFamily
import ai.nuralix.agent.server.live.requestSetMCPConnected
import ai.nuralix.agent.server.live.requestSetPendingInputDelivery
import ai.nuralix.agent.server.live.requestShell
import ai.nuralix.agent.server.live.requestShellOutput
import ai.nuralix.agent.server.live.requestSkills
import ai.nuralix.agent.server.live.requestStageRevert
import ai.nuralix.agent.server.live.requestStartIntegrationOAuth
import ai.nuralix.agent.server.live.requestStopShell
import ai.nuralix.agent.server.live.requestRunningJobs
import ai.nuralix.agent.server.live.requestCancelJob
import ai.nuralix.agent.server.live.requestSwitchAgent
import ai.nuralix.agent.server.live.requestSwitchModel
import ai.nuralix.agent.server.live.requestTranscript
import ai.nuralix.agent.server.live.requestUnarchiveSession
import ai.nuralix.agent.server.live.requestViewSession
import ai.nuralix.agent.server.live.requestWaitForIdle
import ai.nuralix.agent.server.live.subscribeEventsSharingWindows
import ai.nuralix.agent.server.live.uploadFile
import ai.nuralix.agent.server.model.FileReadTarget
import ai.nuralix.agent.server.model.OpenCodeAutocompleteAgent
import ai.nuralix.agent.server.model.OpenCodeAutocompleteCommand
import ai.nuralix.agent.server.model.OpenCodeAutocompleteFile
import ai.nuralix.agent.server.model.OpenCodeAutocompleteMentions
import ai.nuralix.agent.server.model.OpenCodeAutocompleteSkill
import ai.nuralix.agent.server.model.OpenCodeContextReading
import ai.nuralix.agent.server.model.OpenCodeDelivery
import ai.nuralix.agent.server.model.OpenCodeDirectoryListing
import ai.nuralix.agent.server.model.OpenCodeFileReference
import ai.nuralix.agent.server.model.OpenCodeFormValue
import ai.nuralix.agent.server.model.OpenCodeHomeSnapshot
import ai.nuralix.agent.server.model.OpenCodeModelCatalog
import ai.nuralix.agent.server.model.OpenCodeModelRef
import ai.nuralix.agent.server.model.OpenCodeOAuthAttempt
import ai.nuralix.agent.server.model.OpenCodeOAuthStatus
import ai.nuralix.agent.server.model.OpenCodeOutgoingAttachment
import ai.nuralix.agent.server.model.OpenCodePendingInput
import ai.nuralix.agent.server.model.OpenCodePendingRequests
import ai.nuralix.agent.server.model.OpenCodePermissionReply
import ai.nuralix.agent.server.model.OpenCodeRunMessagesPage
import ai.nuralix.agent.server.model.OpenCodeServerCapabilities
import ai.nuralix.agent.server.model.OpenCodeSession
import ai.nuralix.agent.server.model.OpenCodeSessionPage
import ai.nuralix.agent.server.model.OpenCodeSessionPageRequest
import ai.nuralix.agent.server.model.OpenCodeSessionFamily
import ai.nuralix.agent.server.model.OpenCodeShell
import ai.nuralix.agent.server.model.OpenCodeJob
import ai.nuralix.agent.server.model.OpenCodeShellOutputPage
import ai.nuralix.agent.server.model.OpenCodeTranscriptItem
import ai.nuralix.agent.server.model.OpenCodeTranscriptPage
import ai.nuralix.agent.server.model.OpenCodeUploadEvent
import kotlinx.coroutines.flow.Flow
import java.io.File

/**
 * The V2 OpenCode server client: a value of suspend functions, read with
 * `dependency(OpenCodeClient)` and overridden in tests with `copy(...)`. Every call throws
 * [OpenCodeClientError] (or `CancellationException`); every request goes through `NetworkRetry`
 * exactly once. Run a loop that owns its retries under `withRetryPolicy(RetryPolicy.once) { … }`.
 */
data class OpenCodeClient(
    val health: suspend (server: OpenCodeServer) -> Unit,
    /** Redeems a one-time `opencode pair` link for a token-authenticated server, with its other addresses. */
    val redeemPairing: suspend (link: OpenCodePairingLink) -> OpenCodeServer,
    val homeSnapshot: suspend (server: OpenCodeServer) -> OpenCodeHomeSnapshot,
    /** Resolves `childID → parentID` links for active sessions after the Home snapshot publishes. */
    val activeSessionParents: suspend (server: OpenCodeServer, activeIDs: Set<String>, roots: List<String>) -> Map<String, String>,
    /**
     * Root sessions with a pending request among [directories]. Each directory costs location-scoped
     * reads that boot that location: pass a bounded hot set, never the whole history.
     */
    val homeAttention: suspend (server: OpenCodeServer, roots: List<OpenCodeSession>, directories: List<String>) -> Set<String>,
    /** Root sessions whose title contains `query`, newest first (`GET /api/session?search=`). */
    val searchSessions: suspend (server: OpenCodeServer, query: String, limit: Int) -> List<OpenCodeSession>,
    /**
     * One page of root sessions for the drawer: a search's first page, or the page after a
     * cursor (`GET /api/session`). Not location-scoped.
     */
    val sessionPage: suspend (server: OpenCodeServer, request: OpenCodeSessionPageRequest, limit: Int) -> OpenCodeSessionPage =
        { _, _, _ -> OpenCodeSessionPage(emptyList(), null) },
    val transcript: suspend (server: OpenCodeServer, sessionID: String, limit: Int) -> List<OpenCodeTranscriptItem>,
    /** One authoritative message projection. */
    val message: suspend (server: OpenCodeServer, sessionID: String, messageID: String) -> List<OpenCodeTranscriptItem>,
    /** `text` is what the user typed; `files` are uploaded path references folded into the model-visible text. */
    val sendPrompt: suspend (
        server: OpenCodeServer,
        sessionID: String,
        text: String,
        attachments: List<OpenCodeOutgoingAttachment>,
        files: List<OpenCodeFileReference>,
        messageID: String,
        delivery: OpenCodeDelivery,
    ) -> Unit,
    val sendDeliveredPrompt: suspend (server: OpenCodeServer, sessionID: String, text: String, delivery: OpenCodeDelivery?) -> String,
    /** The first completed assistant text after `afterMessageID`, or null when the run produced none. */
    val assistantReply: suspend (server: OpenCodeServer, sessionID: String, afterMessageID: String) -> String?,
    /** The reply of the run a prompt was steered into, past later voice delegations. */
    val runReply: suspend (server: OpenCodeServer, sessionID: String, afterMessageID: String) -> String?,
    /** Streams a local file into the server's temporary directory and finishes with its absolute path. */
    val uploadFile: (server: OpenCodeServer, directory: String?, file: File, name: String) -> Flow<OpenCodeUploadEvent>,
    val waitForIdle: suspend (server: OpenCodeServer, sessionID: String) -> Unit,
    val isSessionActive: suspend (server: OpenCodeServer, sessionID: String) -> Boolean,
    /** One page of a session's history as a voice watch reads a run, newest page first; `cursor` is the previous page's `next`. */
    val runMessages: suspend (server: OpenCodeServer, sessionID: String, cursor: String?) -> OpenCodeRunMessagesPage,
    /** Stops the run and resumes its pending steering messages (`resume=true`). True when a run was going. */
    val interrupt: suspend (server: OpenCodeServer, sessionID: String) -> Boolean,
    /** `id`, when given, names the session: creating it again returns the same one. */
    val createSession: suspend (server: OpenCodeServer, directory: String, id: String?) -> OpenCodeSession,
    val deleteSession: suspend (server: OpenCodeServer, sessionID: String) -> Unit,
    val sessionFamily: suspend (server: OpenCodeServer, root: OpenCodeSession) -> OpenCodeSessionFamily,
    val modelCatalog: suspend (server: OpenCodeServer, directory: String?) -> OpenCodeModelCatalog,
    /** The folders in one directory on the server (its default folder when `path` is null). Never location-scoped. */
    val listDirectory: suspend (server: OpenCodeServer, path: String?) -> OpenCodeDirectoryListing,
    val switchModel: suspend (server: OpenCodeServer, sessionID: String, model: OpenCodeModelRef) -> Unit,
    val familyPendingRequests: suspend (server: OpenCodeServer, sessionIDs: List<String>, directory: String) -> OpenCodePendingRequests,
    val pendingInputs: suspend (server: OpenCodeServer, sessionID: String) -> List<OpenCodePendingInput>,
    /** Moves an undelivered message between steering and queued delivery. */
    val setPendingInputDelivery: suspend (server: OpenCodeServer, sessionID: String, inputID: String, delivery: OpenCodeDelivery) -> Unit,
    /** Withdraws an undelivered message. Already delivered items are a no-op. */
    val cancelPendingInput: suspend (server: OpenCodeServer, sessionID: String, inputID: String) -> Unit,
    /** `message` tells the agent what to do instead; with one, a denial lets it continue. */
    val replyPermission: suspend (server: OpenCodeServer, sessionID: String, requestID: String, reply: OpenCodePermissionReply, message: String?) -> Unit,
    val replyForm: suspend (server: OpenCodeServer, sessionID: String, formID: String, answer: Map<String, OpenCodeFormValue>) -> Unit,
    val cancelForm: suspend (server: OpenCodeServer, sessionID: String, formID: String, message: String?) -> Unit,
    val getSession: suspend (server: OpenCodeServer, sessionID: String) -> OpenCodeSession,
    /** Location-scoped: pass only the open session's directory. */
    val runningShells: suspend (server: OpenCodeServer, directory: String) -> List<OpenCodeShell>,
    /** The session's running background jobs, its descendants' included (`GET /api/experimental/job`). */
    val runningJobs: suspend (server: OpenCodeServer, sessionID: String) -> List<OpenCodeJob>,
    /** Cancels a running job and the work it started; one already finished is a no-op. */
    val cancelJob: suspend (server: OpenCodeServer, jobID: String) -> Unit,
    /** One shell's status, including exited ones the server still retains. */
    val shell: suspend (server: OpenCodeServer, directory: String, shellID: String) -> OpenCodeShell,
    val shellOutput: suspend (server: OpenCodeServer, directory: String, shellID: String, cursor: Int, limit: Int) -> OpenCodeShellOutputPage,
    /** Terminates the shell and discards its retained output. */
    val stopShell: suspend (server: OpenCodeServer, directory: String, shellID: String) -> Unit,
    /** Moves the session's blocking shells to the background. */
    val moveToBackground: suspend (server: OpenCodeServer, sessionID: String) -> Unit,
    val viewSession: suspend (server: OpenCodeServer, sessionID: String, idle: Long) -> Unit,
    /** Reads the session's newest messages for the context the last reply filled. */
    val contextUsage: suspend (server: OpenCodeServer, sessionID: String) -> OpenCodeContextReading,
    val renameSession: suspend (server: OpenCodeServer, sessionID: String, title: String) -> Unit,
    /** Moves the session to another folder on the computer (`POST …/move`), at once when its own folder is gone. */
    val moveSession: suspend (server: OpenCodeServer, sessionID: String, directory: String) -> Unit,
    /** Archives the session (`PATCH {archived: true}`), as the desktop Inbox does. */
    val archiveSession: suspend (server: OpenCodeServer, sessionID: String) -> Unit,
    /** Unarchives the session (`PATCH {archived: false}`), as desktop's Unarchive does. */
    val unarchiveSession: suspend (server: OpenCodeServer, sessionID: String) -> Unit,
    /** The newest archived root sessions (`archived=true`) matching `search` (all when empty), as desktop's Archived list. */
    val archivedSessions: suspend (server: OpenCodeServer, search: String, limit: Int) -> List<OpenCodeSession>,
    /** Queues a compaction; it runs after the session's current run. */
    val compactSession: suspend (server: OpenCodeServer, sessionID: String) -> Unit,
    /** Undoes from a message on (V2's `revert/stage`, as the TUI's `/undo`). */
    val stageRevert: suspend (server: OpenCodeServer, sessionID: String, messageID: String) -> Unit,
    /** Redo: brings back what `stageRevert` hid, files included. */
    val clearRevert: suspend (server: OpenCodeServer, sessionID: String) -> Unit,
    /** Copies the whole session into a new root session. */
    val forkSession: suspend (server: OpenCodeServer, sessionID: String) -> OpenCodeSession,
    /** The `SessionTransfer` JSON body (`{"data": {"info", "messages"}}`). */
    val exportSession: suspend (server: OpenCodeServer, sessionID: String) -> ByteArray,
    val historyPage: suspend (server: OpenCodeServer, sessionID: String, cursor: String?) -> OpenCodeTranscriptPage,
    /** Settings › Developer › Server Details: MCP servers, skills, and sign-ins for the server's own location. */
    val serverCapabilities: suspend (server: OpenCodeServer) -> OpenCodeServerCapabilities,
    val setMCPConnected: suspend (server: OpenCodeServer, name: String, connected: Boolean) -> Unit,
    val startIntegrationOAuth: suspend (server: OpenCodeServer, integrationID: String) -> OpenCodeOAuthAttempt,
    val integrationOAuthStatus: suspend (server: OpenCodeServer, integrationID: String, attemptID: String) -> OpenCodeOAuthStatus,
    val completeIntegrationOAuth: suspend (server: OpenCodeServer, integrationID: String, attemptID: String, code: String) -> Unit,
    val cancelIntegrationOAuth: suspend (server: OpenCodeServer, integrationID: String, attemptID: String) -> Unit,
    /** Skills available in `directory` (`GET /api/skill`). */
    val skills: suspend (server: OpenCodeServer, directory: String?) -> List<OpenCodeAutocompleteSkill>,
    /** Subagents available in `directory` (`GET /api/agent`). */
    val agents: suspend (server: OpenCodeServer, directory: String?) -> List<OpenCodeAutocompleteAgent>,
    /** Primary agents a person can choose in `directory`. */
    val primaryAgents: suspend (server: OpenCodeServer, directory: String?) -> List<OpenCodeAutocompleteAgent>,
    /** Switches the agent for the session's next turns (`POST /api/session/{id}/agent`). */
    val switchAgent: suspend (server: OpenCodeServer, sessionID: String, agent: String) -> Unit,
    /** Slash commands available in `directory` (`GET /api/command`). */
    val commands: suspend (server: OpenCodeServer, directory: String?) -> List<OpenCodeAutocompleteCommand>,
    /** Files matching `query` in `directory` (`GET /api/fs/find`). */
    val findFiles: suspend (server: OpenCodeServer, directory: String, query: String, limit: Int) -> List<OpenCodeAutocompleteFile>,
    /** Root, unarchived sessions to @-mention, newest first. */
    val mentionSessions: suspend (server: OpenCodeServer, search: String, limit: Int) -> List<OpenCodeSession>,
    /** Runs a slash command in `sessionID` (`POST /api/session/{id}/command`). */
    val sendCommand: suspend (
        server: OpenCodeServer,
        sessionID: String,
        name: String,
        text: String,
        mentions: OpenCodeAutocompleteMentions,
        delivery: OpenCodeDelivery,
    ) -> Unit,
    /** Previously fetched Markdown image bytes for a [markdownImageCacheKey], if cached in memory. */
    val cachedMarkdownImage: (cacheKey: String) -> ByteArray?,
    /** Decodes a `data:image/` URL or fetches and caches a Markdown image's bytes from `server`. */
    val markdownImage: suspend (server: OpenCodeServer, directory: String?, source: String, fallback: FileReadTarget?) -> ByteArray?,
    /** Long-lived SSE subscription; the flow throws on disconnect and the caller owns reconnecting. */
    val events: (server: OpenCodeServer) -> Flow<OpenCodeServerEvent>,
    /**
     * Registers this phone for the server's push notifications
     * (`PUT /api/experimental/push/device/:deviceID`) and returns the server's public key for it.
     * `expiresAt` is the callback's expiry in milliseconds since the epoch; `level` is `all` or `attention`.
     */
    val registerPushDevice: suspend (
        server: OpenCodeServer,
        deviceID: String,
        callbackURL: String,
        expiresAt: Long,
        publicKey: String,
        name: String,
        level: String,
    ) -> String,
    /** Stops the server's push notifications to this phone (`DELETE /api/experimental/push/device/:deviceID`). */
    val removePushDevice: suspend (server: OpenCodeServer, deviceID: String) -> Unit,
    /** Whether the server sends push notifications at all (`GET /api/experimental/push`). */
    val offersPush: suspend (server: OpenCodeServer) -> Boolean,
) {
    companion object Key : DependencyKey<OpenCodeClient> {
        /** The cache key [cachedMarkdownImage] takes for a Markdown image on `server`. */
        fun markdownImageKey(server: OpenCodeServer, directory: String?, source: String): String =
            markdownImageCacheKey(server, directory, source).removePrefix("markdown:")

        /** A prompt's reply in a `/message` page. */
        fun assistantReply(messagesJSON: ByteArray, afterMessageID: String, acrossSteers: Boolean = false): String? =
            ai.nuralix.agent.server.live.assistantReply(messagesJSON, afterMessageID, acrossSteers)

        /** A `/message` page's transcript items. */
        fun decodeTranscript(data: ByteArray): List<ai.nuralix.agent.server.model.OpenCodeTranscriptItem> =
            ai.nuralix.agent.server.live.decodeTranscript(data)

        override val liveValue: OpenCodeClient = OpenCodeClient(
            health = ::requestHealth,
            redeemPairing = ::requestRedeemPairing,
            homeSnapshot = ::requestHomeSnapshotSharingWindows,
            activeSessionParents = ::requestActiveSessionParents,
            homeAttention = ::requestHomeAttentionSharingWindows,
            searchSessions = ::requestSearchSessions,
            sessionPage = ::requestSessionPage,
            transcript = ::requestTranscript,
            message = ::requestMessage,
            sendPrompt = ::requestSendPrompt,
            sendDeliveredPrompt = ::requestSendDeliveredPrompt,
            assistantReply = ::requestAssistantReply,
            runReply = ::requestRunReply,
            uploadFile = ::uploadFile,
            waitForIdle = { server, sessionID -> requestWaitForIdle(server, sessionID, dependency(Clock)) },
            isSessionActive = ::requestIsSessionActive,
            runMessages = ::requestRunMessages,
            interrupt = ::requestInterrupt,
            createSession = ::requestCreateSession,
            deleteSession = ::requestDeleteSession,
            sessionFamily = ::requestSessionFamily,
            modelCatalog = ::requestModelCatalog,
            listDirectory = ::requestListDirectory,
            switchModel = ::requestSwitchModel,
            familyPendingRequests = ::requestFamilyPendingRequests,
            pendingInputs = ::requestPendingInputs,
            setPendingInputDelivery = ::requestSetPendingInputDelivery,
            cancelPendingInput = ::requestCancelPendingInput,
            replyPermission = ::requestReplyPermission,
            replyForm = ::requestReplyForm,
            cancelForm = ::requestCancelForm,
            getSession = ::requestGetSession,
            runningShells = ::requestRunningShells,
            runningJobs = ::requestRunningJobs,
            cancelJob = ::requestCancelJob,
            shell = ::requestShell,
            shellOutput = ::requestShellOutput,
            stopShell = ::requestStopShell,
            moveToBackground = ::requestMoveToBackground,
            viewSession = ::requestViewSession,
            contextUsage = ::requestContextUsage,
            renameSession = ::requestRenameSession,
            moveSession = ::requestMoveSession,
            archiveSession = ::requestArchiveSession,
            unarchiveSession = ::requestUnarchiveSession,
            archivedSessions = ::requestArchivedSessions,
            compactSession = ::requestCompactSession,
            stageRevert = ::requestStageRevert,
            clearRevert = ::requestClearRevert,
            forkSession = ::requestForkSession,
            exportSession = ::requestExportSession,
            historyPage = ::requestHistoryPage,
            serverCapabilities = ::requestServerCapabilities,
            setMCPConnected = ::requestSetMCPConnected,
            startIntegrationOAuth = ::requestStartIntegrationOAuth,
            integrationOAuthStatus = ::requestIntegrationOAuthStatus,
            completeIntegrationOAuth = ::requestCompleteIntegrationOAuth,
            cancelIntegrationOAuth = ::requestCancelIntegrationOAuth,
            skills = ::requestSkills,
            agents = ::requestAgents,
            primaryAgents = ::requestPrimaryAgents,
            switchAgent = ::requestSwitchAgent,
            commands = ::requestCommands,
            findFiles = ::requestFindFiles,
            mentionSessions = ::requestMentionSessions,
            sendCommand = ::requestSendCommand,
            cachedMarkdownImage = { dependency(MarkdownImageCache).image("markdown:$it") },
            markdownImage = { server, directory, source, fallback -> requestMarkdownImage(server, directory, source, fallback) },
            events = ::subscribeEventsSharingWindows,
            registerPushDevice = ::requestRegisterPushDevice,
            removePushDevice = ::requestRemovePushDevice,
            offersPush = ::requestOffersPush,
        )

        /**
         * Inert: endpoints a test doesn't override throw `AssertionError`, except routine reads
         * (context, capabilities, autocomplete, background moves, Markdown images), which default
         * to inert values.
         */
        override val testValue: OpenCodeClient
            get() {
                val images = MarkdownImageCache()
                return OpenCodeClient(
                    health = { unimplemented("health") },
                    redeemPairing = { unimplemented("redeemPairing") },
                    homeSnapshot = { unimplemented("homeSnapshot") },
                    activeSessionParents = { _, _, _ -> emptyMap() },
                    homeAttention = { _, _, _ -> unimplemented("homeAttention") },
                    searchSessions = { _, _, _ -> unimplemented("searchSessions") },
                    transcript = { _, _, _ -> unimplemented("transcript") },
                    message = { _, _, _ -> unimplemented("message") },
                    sendPrompt = { _, _, _, _, _, _, _ -> unimplemented("sendPrompt") },
                    sendDeliveredPrompt = { _, _, _, _ -> unimplemented("sendDeliveredPrompt") },
                    assistantReply = { _, _, _ -> unimplemented("assistantReply") },
                    runReply = { _, _, _ -> unimplemented("runReply") },
                    uploadFile = { _, _, _, _ -> unimplemented("uploadFile") },
                    waitForIdle = { _, _ -> unimplemented("waitForIdle") },
                    isSessionActive = { _, _ -> unimplemented("isSessionActive") },
                    runMessages = { _, _, _ -> unimplemented("runMessages") },
                    interrupt = { _, _ -> unimplemented("interrupt") },
                    createSession = { _, _, _ -> unimplemented("createSession") },
                    deleteSession = { _, _ -> unimplemented("deleteSession") },
                    sessionFamily = { _, _ -> unimplemented("sessionFamily") },
                    modelCatalog = { _, _ -> unimplemented("modelCatalog") },
                    listDirectory = { _, _ -> unimplemented("listDirectory") },
                    switchModel = { _, _, _ -> unimplemented("switchModel") },
                    familyPendingRequests = { _, _, _ -> unimplemented("familyPendingRequests") },
                    pendingInputs = { _, _ -> unimplemented("pendingInputs") },
                    setPendingInputDelivery = { _, _, _, _ -> unimplemented("setPendingInputDelivery") },
                    cancelPendingInput = { _, _, _ -> unimplemented("cancelPendingInput") },
                    replyPermission = { _, _, _, _, _ -> unimplemented("replyPermission") },
                    replyForm = { _, _, _, _ -> unimplemented("replyForm") },
                    cancelForm = { _, _, _, _ -> unimplemented("cancelForm") },
                    getSession = { _, _ -> unimplemented("getSession") },
                    runningShells = { _, _ -> unimplemented("runningShells") },
                    runningJobs = { _, _ -> emptyList() },
                    cancelJob = { _, _ -> },
                    shell = { _, _, _ -> unimplemented("shell") },
                    shellOutput = { _, _, _, _, _ -> unimplemented("shellOutput") },
                    stopShell = { _, _, _ -> unimplemented("stopShell") },
                    moveToBackground = { _, _ -> },
                    viewSession = { _, _, _ -> unimplemented("viewSession") },
                    contextUsage = { _, _ -> OpenCodeContextReading.Inconclusive },
                    renameSession = { _, _, _ -> unimplemented("renameSession") },
                    moveSession = { _, _, _ -> throw OpenCodeClientError("Unstubbed") },
                    archiveSession = { _, _ -> unimplemented("archiveSession") },
                    unarchiveSession = { _, _ -> unimplemented("unarchiveSession") },
                    archivedSessions = { _, _, _ -> unimplemented("archivedSessions") },
                    compactSession = { _, _ -> unimplemented("compactSession") },
                    stageRevert = { _, _, _ -> unimplemented("stageRevert") },
                    clearRevert = { _, _ -> unimplemented("clearRevert") },
                    forkSession = { _, _ -> unimplemented("forkSession") },
                    exportSession = { _, _ -> unimplemented("exportSession") },
                    historyPage = { _, _, _ -> unimplemented("historyPage") },
                    serverCapabilities = { OpenCodeServerCapabilities.empty },
                    setMCPConnected = { _, _, _ -> },
                    startIntegrationOAuth = { _, _ -> throw OpenCodeClientError("Unstubbed") },
                    integrationOAuthStatus = { _, _, _ -> OpenCodeOAuthStatus.Pending },
                    completeIntegrationOAuth = { _, _, _, _ -> },
                    cancelIntegrationOAuth = { _, _, _ -> },
                    skills = { _, _ -> emptyList() },
                    agents = { _, _ -> emptyList() },
                    primaryAgents = { _, _ -> emptyList() },
                    switchAgent = { _, _, _ -> },
                    commands = { _, _ -> emptyList() },
                    findFiles = { _, _, _, _ -> emptyList() },
                    mentionSessions = { _, _, _ -> emptyList() },
                    sendCommand = { _, _, _, _, _, _ -> },
                    cachedMarkdownImage = { images.image("markdown:$it") },
                    markdownImage = { server, directory, source, fallback -> requestMarkdownImage(server, directory, source, fallback, images) },
                    events = { unimplemented("events") },
                    registerPushDevice = { _, _, _, _, _, _, _ -> unimplemented("registerPushDevice") },
                    removePushDevice = { _, _ -> unimplemented("removePushDevice") },
                    offersPush = { unimplemented("offersPush") },
                )
            }

        private fun unimplemented(name: String): Nothing = throw AssertionError("Unimplemented: OpenCodeClient.$name")
    }
}
