package moe.nea.jesse.events

import net.minecraft.world.item.ItemStack
import net.minecraft.world.inventory.Slot
import net.minecraft.world.inventory.ClickType
import moe.nea.jesse.util.CommonSoundEffects
import moe.nea.jesse.util.MC
import moe.nea.jesse.util.grey
import moe.nea.jesse.util.hover
import moe.nea.jesse.util.red
import moe.nea.jesse.util.tr

data class IsSlotProtectedEvent(
    val slot: Slot?,
    val actionType: ClickType,
    var isProtected: Boolean,
    val itemStackOverride: ItemStack?,
    val origin: MoveOrigin,
    var silent: Boolean = false,
) : JesseEvent() {
	val itemStack get() = itemStackOverride ?: slot!!.item

	fun protect() {
		if (!isProtected) {
			silent = false
		}
		isProtected = true
	}

	fun protectSilent() {
		if (!isProtected) {
			silent = true
		}
		isProtected = true
	}

	enum class MoveOrigin {
		DROP_FROM_HOTBAR,
		SALVAGE,
		INVENTORY_MOVE
		;
	}

	companion object : JesseEventBus<IsSlotProtectedEvent>() {
		@JvmStatic
		@JvmOverloads
		fun shouldBlockInteraction(
            slot: Slot?, action: ClickType,
            origin: MoveOrigin,
            itemStackOverride: ItemStack? = null,
		): Boolean {
			if (slot == null && itemStackOverride == null) return false
			val event = IsSlotProtectedEvent(slot, action, false, itemStackOverride, origin)
			publish(event)
			if (event.isProtected && !event.silent) {
				MC.sendChat(tr("jesse.protectitem", "Jesse protected your item: ${event.itemStack.hoverName}.\n")
					            .red()
					            .append(tr("jesse.protectitem.hoverhint", "Hover for more info.").grey())
					            .hover(tr("jesse.protectitem.hint",
					                      "To unlock this item use the Lock Slot or Lock Item keybind from Jesse while hovering over this item. If this is a bound slot, you can use disable the Lock Bound Slots setting.")))
				CommonSoundEffects.playFailure()
			}
			return event.isProtected
		}
	}
}
