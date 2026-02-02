package com.afsdelusions.systems

import com.afsdelusions.components.PlayerRPGComponent
import com.afsdelusions.events.GiveXPEvent
import com.hypixel.hytale.component.Archetype
import com.hypixel.hytale.component.CommandBuffer
import com.hypixel.hytale.component.Ref
import com.hypixel.hytale.component.Store
import com.hypixel.hytale.component.query.Query
import com.hypixel.hytale.server.core.Message
import com.hypixel.hytale.server.core.modules.entity.damage.Damage.EntitySource
import com.hypixel.hytale.server.core.modules.entity.damage.DeathComponent
import com.hypixel.hytale.server.core.modules.entity.damage.DeathSystems
import com.hypixel.hytale.server.core.universe.PlayerRef
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore

class XPGainSystem : DeathSystems.OnDeathSystem() {
    companion object {
        const val XP_PER_KILL = 50L
    }

    override fun getQuery(): Query<EntityStore> {
        return Archetype.of(DeathComponent.getComponentType())
    }

    override fun onComponentAdded(
        ref: Ref<EntityStore>,
        deathComponent: DeathComponent,
        store: Store<EntityStore>,
        commandBuffer: CommandBuffer<EntityStore?>
    ) {
        val deathInfo = deathComponent.deathInfo ?: return
        val source = deathInfo.source as? EntitySource ?: return

        val killerRef: Ref<EntityStore> = source.ref
        if (!killerRef.isValid) return

        val killer = store.getComponent(killerRef, PlayerRef.getComponentType()) ?: return
        store.getComponent(killerRef, PlayerRPGComponent.getComponentType()) ?: return

        killer.sendMessage(Message.raw("+${XP_PER_KILL} XP"))
        GiveXPEvent.dispatch(killerRef, XP_PER_KILL)
    }
}