package moe.nea.jesse.events

data class WorldMouseMoveEvent(val deltaX: Double, val deltaY: Double) : JesseEvent.Cancellable() {
	companion object : JesseEventBus<WorldMouseMoveEvent>()
}
