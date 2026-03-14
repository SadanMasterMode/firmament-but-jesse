package moe.nea.jesse.events

class WorldReadyEvent : JesseEvent() {
	companion object : JesseEventBus<WorldReadyEvent>()
//	class FullyLoaded : JesseEvent() {
//		companion object : JesseEventBus<FullyLoaded>() {
//			 TODO: check WorldLoadingState
//		}
//	}
}
