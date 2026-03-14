
package moe.nea.jesse.events

import net.minecraft.world.entity.Entity

data class EntityDespawnEvent(
    val entity: Entity?, val entityId: Int,
    val reason: Entity.RemovalReason,
) : JesseEvent() {
    companion object: JesseEventBus<EntityDespawnEvent>()
}
