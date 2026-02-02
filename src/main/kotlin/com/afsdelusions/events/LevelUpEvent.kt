package com.afsdelusions.events

import com.hypixel.hytale.component.Ref
import com.hypixel.hytale.event.IEvent
import com.hypixel.hytale.server.core.HytaleServer
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore

data class LevelUpEvent(val playerRef: Ref<EntityStore>, val oldLevel: Int, val newLevel: Int): IEvent<Void> {
    companion object {
        fun dispatch(playerRef: Ref<EntityStore>, oldLevel: Int, newLevel: Int) {
            val dispatcher = HytaleServer.get().eventBus.dispatchFor(LevelUpEvent::class.java)
            if (dispatcher.hasListener()) {
                dispatcher.dispatch(LevelUpEvent(playerRef, oldLevel, newLevel))
            }
        }
    }

    val levelsGained: Int
        get() = newLevel - oldLevel
}