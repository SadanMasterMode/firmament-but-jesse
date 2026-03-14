
package moe.nea.jesse.events

class ClientStartedEvent : JesseEvent() {
    companion object : JesseEventBus<ClientStartedEvent>()
}
