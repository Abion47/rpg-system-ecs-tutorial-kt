package com.afsdelusions.systems

import com.afsdelusions.components.PlayerRPGComponent
import com.hypixel.hytale.component.*
import com.hypixel.hytale.component.query.Query
import com.hypixel.hytale.component.system.RefSystem
import com.hypixel.hytale.server.core.Message
import com.hypixel.hytale.server.core.universe.PlayerRef
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore

class PlayerJoinSystem : RefSystem<EntityStore>() {
    override fun getQuery(): Query<EntityStore> {
        return Archetype.of(PlayerRef.getComponentType())
    }

    override fun onEntityAdded(
        ref: Ref<EntityStore>,
        addReason: AddReason,
        store: Store<EntityStore>,
        commandBuffer: CommandBuffer<EntityStore>,
    ) {
        if (addReason != AddReason.LOAD) return;

        val playerRef = store.getComponent(ref, PlayerRef.getComponentType()) ?: return

        val rpgType = PlayerRPGComponent.getComponentType()

        when (val rpg = store.getComponent(ref, rpgType)) {
            null -> {
                commandBuffer.addComponent(ref, rpgType, PlayerRPGComponent())
                playerRef.sendMessage(Message.raw("Welcome! Your adventure begins at level 1."))
            }
            else -> playerRef.sendMessage(
                Message.raw(
                    "Welcome back! Level ${rpg.level} (${rpg.totalExperience} XP)")
            )
        }
    }

    override fun onEntityRemove(
        ref: Ref<EntityStore>,
        removeReason: RemoveReason,
        store: Store<EntityStore>,
        commandBuffer: CommandBuffer<EntityStore>,
    ) {}
}