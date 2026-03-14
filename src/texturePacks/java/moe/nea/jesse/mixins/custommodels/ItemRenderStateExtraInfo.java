package moe.nea.jesse.mixins.custommodels;

import moe.nea.jesse.features.texturepack.HeadModelChooser;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStackRenderState.class)
public class ItemRenderStateExtraInfo implements HeadModelChooser.HasExplicitHeadModelMarker {
	@Unique
	boolean hasExplicitHead_jesse = false;

	@Inject(method = "clear", at = @At("HEAD"))
	private void clear(CallbackInfo ci) {
		hasExplicitHead_jesse = false;
	}

	@Override
	public void markExplicitHead_Jesse() {
		hasExplicitHead_jesse = true;
	}

	@Override
	public boolean isExplicitHeadModel_Jesse() {
		return hasExplicitHead_jesse;
	}
}
