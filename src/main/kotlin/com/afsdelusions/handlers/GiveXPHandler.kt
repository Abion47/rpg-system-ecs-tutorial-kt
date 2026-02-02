package com.afsdelusions.handlers

import com.afsdelusions.components.PlayerRPGComponent
import com.afsdelusions.events.GiveXPEvent
import com.afsdelusions.events.LevelUpEvent
import java.util.function.Consumer

class GiveXPHandler : Consumer<GiveXPEvent> {
    override fun accept(event: GiveXPEvent) {
        if (!event.playerRef.isValid) return

        val store = event.playerRef.store;

        val rpg = store.getComponent(event.playerRef, PlayerRPGComponent.getComponentType()) ?: return;

        val oldLevel = rpg.level;
        val leveledUp = rpg.addExperience(event.amount)

        if (leveledUp) {
            LevelUpEvent.dispatch(event.playerRef, oldLevel, rpg.level)
        }
    }
}