package moe.nea.jesse.events

import net.minecraft.world.item.ItemStack
import moe.nea.jesse.util.MC

sealed class ChestInventoryUpdateEvent : JesseEvent() {
	companion object : JesseEventBus<ChestInventoryUpdateEvent>()
	data class Single(val slot: Int, val stack: ItemStack) : ChestInventoryUpdateEvent()
	data class Multi(val contents: List<ItemStack>) : ChestInventoryUpdateEvent()
	val inventory = MC.screen
}
