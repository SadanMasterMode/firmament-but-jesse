

package moe.nea.jesse.events

import net.minecraft.network.protocol.Packet

data class OutgoingPacketEvent(val packet: Packet<*>) : JesseEvent.Cancellable() {
    companion object : JesseEventBus<OutgoingPacketEvent>()
}
