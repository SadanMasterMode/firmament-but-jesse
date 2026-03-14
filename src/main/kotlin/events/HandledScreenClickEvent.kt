package moe.nea.jesse.events

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen

data class HandledScreenClickEvent(
	val screen: AbstractContainerScreen<*>,
	val mouseX: Double, val mouseY: Double, val button: Int
) :
	JesseEvent.Cancellable() {
	companion object : JesseEventBus<HandledScreenClickEvent>()
}
