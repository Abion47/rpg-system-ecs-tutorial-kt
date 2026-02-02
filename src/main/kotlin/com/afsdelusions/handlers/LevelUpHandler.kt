package com.afsdelusions.handlers

import com.afsdelusions.components.PlayerRPGComponent
import com.afsdelusions.events.GiveXPEvent
import com.afsdelusions.events.LevelUpEvent
import com.hypixel.hytale.server.core.Message
import com.hypixel.hytale.server.core.universe.PlayerRef
import java.util.function.Consumer

class LevelUpHandler : Consumer<LevelUpEvent> {
    override fun accept(event: LevelUpEvent) {
        if (!event.playerRef.isValid) return

        val store = event.playerRef.store
        val playerRef = store.getComponent(event.playerRef, PlayerRef.getComponentType()) ?: return

        val message = when (event.levelsGained) {
            1 -> "LEVEL UP! You are now level ${event.newLevel}!"
            else -> "LEVEL UP! +${event.levelsGained} levels! Now level ${event.newLevel}!"
        }

        playerRef.sendMessage(Message.raw(message))
    }
}