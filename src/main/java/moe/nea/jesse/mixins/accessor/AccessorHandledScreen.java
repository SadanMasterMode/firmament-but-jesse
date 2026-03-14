package moe.nea.jesse.mixins.accessor;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractContainerScreen.class)
public interface AccessorHandledScreen {
    @Accessor("hoveredSlot")
    @Nullable
	Slot getFocusedSlot_Jesse();

    @Accessor("imageWidth")
    int getBackgroundWidth_Jesse();

    @Accessor("imageWidth")
    void setBackgroundWidth_Jesse(int newBackgroundWidth);

    @Accessor("imageHeight")
    int getBackgroundHeight_Jesse();

    @Accessor("imageHeight")
    void setBackgroundHeight_Jesse(int newBackgroundHeight);

    @Accessor("leftPos")
    int getX_Jesse();

    @Accessor("leftPos")
    void setX_Jesse(int newX);

    @Accessor("topPos")
    int getY_Jesse();

    @Accessor("topPos")
    void setY_Jesse(int newY);

}
