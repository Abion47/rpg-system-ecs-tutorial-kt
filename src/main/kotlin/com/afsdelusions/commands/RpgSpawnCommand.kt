package com.afsdelusions.commands

import com.hypixel.hytale.codec.validation.Validators
import com.hypixel.hytale.component.Ref
import com.hypixel.hytale.component.Store
import com.hypixel.hytale.math.vector.Vector3f
import com.hypixel.hytale.math.vector.Vector3d
import com.hypixel.hytale.server.core.Message
import com.hypixel.hytale.server.core.command.system.CommandContext
import com.hypixel.hytale.server.core.command.system.arguments.system.OptionalArg
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand
import com.hypixel.hytale.server.core.modules.entity.component.TransformComponent
import com.hypixel.hytale.server.core.universe.PlayerRef
import com.hypixel.hytale.server.core.universe.world.World
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore
import com.hypixel.hytale.server.npc.NPCPlugin
import java.util.concurrent.ThreadLocalRandom

class RpgSpawnCommand : AbstractPlayerCommand("spawn", "Spawn NPCs around you") {
    companion object {
        const val DEFAULT_TYPE = "Skeleton"
        const val DEFAULT_COUNT = 5
        const val MAX_COUNT = 50

        const val SPAWN_RADIUS = 6.0
        const val HALF_SPAWN_RADIUS = SPAWN_RADIUS / 2
    }

    private val typeArg: OptionalArg<String> = withOptionalArg("type", "NPC Type", ArgTypes.STRING)
    private val countArg: OptionalArg<Int> = withOptionalArg("count", "Amount (1-50)", ArgTypes.INTEGER)
        .addValidator(Validators.range(1, MAX_COUNT))

    override fun execute(
        context: CommandContext,
        store: Store<EntityStore>,
        ref: Ref<EntityStore>,
        playerRef: PlayerRef,
        world: World
    ) {
        val npcType = typeArg.get(context) ?: DEFAULT_TYPE
        val npcCount = countArg.get(context) ?: DEFAULT_COUNT

        val npcPlugin = NPCPlugin.get()

        val roleIndex = npcPlugin.getIndex(npcType)
        if (roleIndex < 0) {
            playerRef.sendMessage(Message.raw("Unknown NPC: $npcType"))
            return
        }

        val transform = store.getComponent(ref, TransformComponent.getComponentType())
        if (transform == null) {
            playerRef.sendMessage(Message.raw("Error: Could not get player position"))
            return
        }

        val playerPos = transform.position
        val worldStore = world.entityStore.store
        val random = ThreadLocalRandom.current()
        var spawned = 0

        repeat (npcCount) {
            val spawnPos = Vector3d(
                playerPos.x + random.nextDouble() * SPAWN_RADIUS - HALF_SPAWN_RADIUS,
                playerPos.y + 0.5,
                playerPos.z + random.nextDouble() * SPAWN_RADIUS - HALF_SPAWN_RADIUS,
            )

            val result = npcPlugin.spawnNPC(worldStore, npcType, null, spawnPos, Vector3f.ZERO)
            if (result != null && result.first() != null) spawned++
        }

        playerRef.sendMessage(Message.raw("Spawned $spawned $npcType"))
    }
}