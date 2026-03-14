
package moe.nea.jesse.util

import me.shedaniel.math.Color
import net.minecraft.world.item.ItemStack
import moe.nea.jesse.events.JesseEvent
import moe.nea.jesse.events.JesseEventBus

data class DurabilityBarEvent(
    val item: ItemStack,
) : JesseEvent() {
    data class DurabilityBar(
        val color: Color,
        val percentage: Float,
    )

    var barOverride: DurabilityBar? = null

    companion object : JesseEventBus<DurabilityBarEvent>()
}
