package moe.nea.jesse.compat.sodium

import moe.nea.jesse.util.compatloader.CompatMeta
import moe.nea.jesse.util.compatloader.ICompatMeta
import net.fabricmc.loader.api.FabricLoader

@CompatMeta
object Compat : ICompatMeta {
	override fun shouldLoad(): Boolean {
		return FabricLoader.getInstance().isModLoaded("sodium")
	}
}
