package ai.nuralix.agent.feature.system

/**
 * `SceneWindow` lives in `:core` ([ai.nuralix.agent.core.scene.SceneWindowClient]) so the in-app browser
 * (`:feature:media`) can open links from its window; this name keeps the system and session call
 * sites unchanged.
 */
typealias SceneWindowClient = ai.nuralix.agent.core.scene.SceneWindowClient
