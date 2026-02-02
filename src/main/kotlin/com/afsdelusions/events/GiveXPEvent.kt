package com.afsdelusions.events

import com.hypixel.hytale.component.Ref
import com.hypixel.hytale.event.IEvent
import com.hypixel.hytale.server.core.HytaleServer
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore

data class GiveXPEvent(val playerRef: Ref<EntityStore>, val amount: Long): IEvent<Void> {
    companion object {
        fun dispatch(playerRef: Ref<EntityStore>, amount: Long) {
            val dispatcher = HytaleServer.get().eventBus.dispatchFor(GiveXPEvent::class.java)
            if (dispatcher.hasListener()) {
                dispatcher.dispatch(GiveXPEvent(playerRef, amount))
            }
        }
    }
}