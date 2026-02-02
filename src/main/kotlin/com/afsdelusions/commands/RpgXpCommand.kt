package com.afsdelusions.commands

import com.afsdelusions.components.PlayerRPGComponent
import com.afsdelusions.events.GiveXPEvent
import com.hypixel.hytale.codec.validation.Validators
import com.hypixel.hytale.component.Ref
import com.hypixel.hytale.component.Store
import com.hypixel.hytale.server.core.Message
import com.hypixel.hytale.server.core.command.system.CommandContext
import com.hypixel.hytale.server.core.command.system.arguments.system.OptionalArg
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand
import com.hypixel.hytale.server.core.universe.PlayerRef
import com.hypixel.hytale.server.core.universe.world.World
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore

class RpgXpCommand : AbstractPlayerCommand("xp", "Give yourself XP") {
    companion object {
        const val DEFAULT_AMOUNT = 50
    }

    private val amountArg = withOptionalArg("amount", "XP amount (>0)", ArgTypes.INTEGER)
        .addValidator(Validators.greaterThan(0))

    override fun execute(
        context: CommandContext,
        store: Store<EntityStore>,
        ref: Ref<EntityStore>,
        playerRef: PlayerRef,
        world: World
    ) {
        val amount = amountArg.get(context) ?: DEFAULT_AMOUNT

        if (store.getComponent(ref, PlayerRPGComponent.getComponentType()) == null) {
            playerRef.sendMessage(Message.raw("No RPG data found"))
            return
        }

        playerRef.sendMessage(Message.raw("+$amount XP"))
        GiveXPEvent.dispatch(ref, amount.toLong())
    }
}