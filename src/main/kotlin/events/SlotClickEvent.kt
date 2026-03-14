
package moe.nea.jesse.events

import net.minecraft.world.item.ItemStack
import net.minecraft.world.inventory.Slot
import net.minecraft.world.inventory.ClickType

data class SlotClickEvent(
    val slot: Slot,
    val stack: ItemStack,
    val button: Int,
    val actionType: ClickType,
) : JesseEvent() {
    companion object : JesseEventBus<SlotClickEvent>()
}
