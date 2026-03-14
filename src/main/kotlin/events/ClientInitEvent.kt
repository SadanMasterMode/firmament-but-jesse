package moe.nea.jesse.events

class ClientInitEvent : JesseEvent() {
	companion object : JesseEventBus<ClientInitEvent>()
}
