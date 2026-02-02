package com.afsdelusions

import com.afsdelusions.commands.RpgCommand
import com.afsdelusions.components.PlayerRPGComponent
import com.afsdelusions.events.GiveXPEvent
import com.afsdelusions.events.LevelUpEvent
import com.afsdelusions.handlers.GiveXPHandler
import com.afsdelusions.handlers.LevelUpHandler
import com.afsdelusions.systems.PlayerJoinSystem
import com.afsdelusions.systems.XPGainSystem
import com.hypixel.hytale.server.core.plugin.JavaPlugin
import com.hypixel.hytale.server.core.plugin.JavaPluginInit
import javax.annotation.Nonnull

class RpgSystemsTutorial(@Nonnull init: JavaPluginInit): JavaPlugin(init) {
    override fun setup() {
        val registry = entityStoreRegistry

        val rpgType = registry.registerComponent(
            PlayerRPGComponent::class.java,
            "MiniRPG_PlayerData",
            PlayerRPGComponent.CODEC
        )
        PlayerRPGComponent.setComponentType(rpgType)

        registry.registerSystem(PlayerJoinSystem())
        registry.registerSystem(XPGainSystem())

        eventRegistry.register(GiveXPEvent::class.java, GiveXPHandler())
        eventRegistry.register(LevelUpEvent::class.java, LevelUpHandler())

        commandRegistry.registerCommand(RpgCommand())
    }
}