package com.afsdelusions.commands

import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection

class RpgCommand : AbstractCommandCollection("rpg", "RPG Debug Commands") {
    init {
        addSubCommand(RpgSpawnCommand())
        addSubCommand(RpgXpCommand())
        addSubCommand(RpgStatsCommand())
    }
}