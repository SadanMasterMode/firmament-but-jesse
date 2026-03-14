package moe.nea.jesse.events

import io.github.moulberry.repo.NEURepository

data class ReloadRegistrationEvent(val repo: NEURepository) : JesseEvent() {
    companion object : JesseEventBus<ReloadRegistrationEvent>()
}
