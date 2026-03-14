

package moe.nea.jesse.util.accessors

import me.shedaniel.math.Rectangle
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
import moe.nea.jesse.mixins.accessor.AccessorHandledScreen

fun AbstractContainerScreen<*>.getProperRectangle(): Rectangle {
    this.castAccessor()
    return Rectangle(
        getX_Jesse(),
        getY_Jesse(),
        getBackgroundWidth_Jesse(),
        getBackgroundHeight_Jesse()
    )
}
