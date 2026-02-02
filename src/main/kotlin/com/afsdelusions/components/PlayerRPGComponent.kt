package com.afsdelusions.components

import com.afsdelusions.level.XPTable
import com.hypixel.hytale.codec.Codec
import com.hypixel.hytale.codec.KeyedCodec
import com.hypixel.hytale.codec.builder.BuilderCodec
import com.hypixel.hytale.component.Component
import com.hypixel.hytale.component.ComponentType
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore
import java.util.function.Supplier

class PlayerRPGComponent() : Component<EntityStore> {
    companion object {
        private lateinit var TYPE: ComponentType<EntityStore, PlayerRPGComponent?>
        fun getComponentType() = TYPE
        fun setComponentType(type: ComponentType<EntityStore, PlayerRPGComponent?>) {
            TYPE = type
        }

        val CODEC: BuilderCodec<PlayerRPGComponent?> = BuilderCodec
            .builder<PlayerRPGComponent?>(PlayerRPGComponent::class.java, Supplier { PlayerRPGComponent() })
            .append<Long?>(
                KeyedCodec<Long?>("TotalExperience", Codec.LONG),
                { component: PlayerRPGComponent, value: Long -> component.totalExperience = value },
                { component: PlayerRPGComponent -> component.totalExperience }
            ).add()
            .build()
    }

    var totalExperience = 0L

    val level: Int
        get() = XPTable.getLevelForXP(totalExperience)

    val currentLevelXp: Long
        get() = XPTable.getXPInCurrentLevel(totalExperience)

    val xpToNextLevel: Long
        get() = XPTable.getXPToNextLevel(totalExperience)

    val progress: Float
        get() = XPTable.getProgressToNextLevel(totalExperience)

    val isMaxLevel: Boolean
        get() = level >= XPTable.MAX_LEVEL

    constructor(totalExperience: Long) : this() {
        this.totalExperience = totalExperience
    }

    fun addExperience(amount: Long): Boolean {
        if (amount <= 0) return false;

        val oldLevel = level
        totalExperience += amount
        val newLevel = level

        return newLevel > oldLevel
    }

    override fun clone(): PlayerRPGComponent {
        return PlayerRPGComponent(totalExperience)
    }
}