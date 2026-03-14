package moe.nea.jesse.events

data class PartyMessageReceivedEvent(
	val from: ProcessChatEvent,
	val message: String,
	val name: String,
) : JesseEvent() {
	companion object : JesseEventBus<PartyMessageReceivedEvent>()
}
