

package moe.nea.jesse.events

data class TickEvent(val tickCount: Int) : JesseEvent() {
	// TODO: introduce a client / server tick system.
	//       client ticks should ignore the game state
	//       server ticks should per-tick count packets received by the server
    companion object : JesseEventBus<TickEvent>()
}
