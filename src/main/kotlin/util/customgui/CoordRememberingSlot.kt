
package moe.nea.jesse.util.customgui

import net.minecraft.world.inventory.Slot

interface CoordRememberingSlot {
    fun rememberCoords_jesse()
    fun restoreCoords_jesse()
    fun getOriginalX_jesse(): Int
    fun getOriginalY_jesse(): Int
}

val Slot.originalX get() = (this as CoordRememberingSlot).getOriginalX_jesse()
val Slot.originalY get() = (this as CoordRememberingSlot).getOriginalY_jesse()
