package moe.nea.jesse.mixins.render.entitytints;

import moe.nea.jesse.events.EntityRenderTintEvent;
import moe.nea.jesse.util.render.TintedOverlayTexture;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
public class EntityRenderStateTint implements EntityRenderTintEvent.HasTintRenderState {
	@Unique
	int tint = -1;
	@Unique
	TintedOverlayTexture overlayTexture;
	@Unique
	boolean hasTintOverride = false;

	@Override
	public int getTint_jesse() {
		return tint;
	}

	@Override
	public void setTint_jesse(int i) {
		tint = i;
		hasTintOverride = true;
	}

	@Override
	public boolean getHasTintOverride_jesse() {
		return hasTintOverride;
	}

	@Override
	public void setHasTintOverride_jesse(boolean b) {
		hasTintOverride = b;
	}

	@Override
	public void reset_jesse() {
		hasTintOverride = false;
		overlayTexture = null;
	}

	@Override
	public @Nullable TintedOverlayTexture getOverlayTexture_jesse() {
		return overlayTexture;
	}

	@Override
	public void setOverlayTexture_jesse(@Nullable TintedOverlayTexture tintedOverlayTexture) {
		this.overlayTexture = tintedOverlayTexture;
	}
}
