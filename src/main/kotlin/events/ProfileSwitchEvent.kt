package moe.nea.jesse.events

import java.util.UUID

data class ProfileSwitchEvent(val oldProfile: UUID?, val newProfile: UUID?) : JesseEvent() {
	companion object : JesseEventBus<ProfileSwitchEvent>()
}
