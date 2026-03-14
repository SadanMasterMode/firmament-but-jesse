package moe.nea.jesse.features.mining

import moe.nea.jesse.Jesse
import moe.nea.jesse.annotations.Subscribe
import moe.nea.jesse.events.SlotRenderEvents
import moe.nea.jesse.util.MC
import moe.nea.jesse.util.data.Config
import moe.nea.jesse.util.data.ManagedConfig
import moe.nea.jesse.util.mc.loreAccordingToNbt
import moe.nea.jesse.util.unformattedString

object CommissionFeatures {
	@Config
	object TConfig : ManagedConfig("commissions", Category.MINING) {
		val highlightCompletedCommissions by toggle("highlight-completed") { true }
	}


	@Subscribe
	fun onSlotRender(event: SlotRenderEvents.Before) {
		if (!TConfig.highlightCompletedCommissions) return
		if (MC.screenName != "Commissions") return
		val stack = event.slot.item
		if (stack.loreAccordingToNbt.any { it.unformattedString == "COMPLETED" }) {
			event.highlight(Jesse.identifier("completed_commission_background"))
		}
	}
}
