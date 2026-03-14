
package moe.nea.jesse.util.customgui

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen

@Suppress("FunctionName")
interface HasCustomGui {
    fun getCustomGui_Jesse(): CustomGui?
    fun setCustomGui_Jesse(gui: CustomGui?)
}

var <T : AbstractContainerScreen<*>> T.customGui: CustomGui?
    get() = (this as HasCustomGui).getCustomGui_Jesse()
    set(value) {
        (this as HasCustomGui).setCustomGui_Jesse(value)
    }

