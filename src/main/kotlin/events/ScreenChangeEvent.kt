

package moe.nea.jesse.events

import net.minecraft.client.gui.screens.Screen

data class ScreenChangeEvent(val old: Screen?, val new: Screen?) : JesseEvent.Cancellable() {
    var overrideScreen: Screen? = null
    companion object : JesseEventBus<ScreenChangeEvent>()
}
