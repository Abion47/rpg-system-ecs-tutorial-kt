package com.afsdelusions.commands

import com.afsdelusions.components.PlayerRPGComponent
import com.hypixel.hytale.component.Ref
import com.hypixel.hytale.component.Store
import com.hypixel.hytale.server.core.Message
import com.hypixel.hytale.server.core.command.system.CommandContext
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand
import com.hypixel.hytale.server.core.universe.PlayerRef
import com.hypixel.hytale.server.core.universe.world.World
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore

class RpgStatsCommand : AbstractPlayerCommand("stats", "Show your RPG stats") {
    override fun execute(
        context: CommandContext,
        store: Store<EntityStore>,
        ref: Ref<EntityStore>,
        playerRef: PlayerRef,
        world: World
    ) {
        val rpg = store.getComponent(ref, PlayerRPGComponent.getComponentType())
        if (rpg == null) {
            playerRef.sendMessage(Message.raw("No RPG data found"))
            return
        }

        val level = rpg.level
        val totalXp = rpg.totalExperience
        val currentXp = rpg.currentLevelXp
        val toNext = rpg.xpToNextLevel
        val progress = (rpg.progress * 100).toInt()

        playerRef.sendMessage(Message.raw("=== RPG Stats ==="))
        playerRef.sendMessage(Message.raw("Level: ${level}${if (rpg.isMaxLevel) " (MAX)" else ""}"))
        playerRef.sendMessage(Message.raw("Total XP: $totalXp"))

        if (!rpg.isMaxLevel) {
            playerRef.sendMessage(Message.raw("Progress: $currentXp/${currentXp + toNext} ($progress%)"))
            playerRef.sendMessage(Message.raw("To next level: $toNext"))
        }
    }
}