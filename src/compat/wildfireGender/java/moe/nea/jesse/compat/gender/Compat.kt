package moe.nea.jesse.compat.gender

import net.fabricmc.loader.api.FabricLoader
import moe.nea.jesse.util.compatloader.CompatMeta
import moe.nea.jesse.util.compatloader.ICompatMeta

@CompatMeta
object Compat : ICompatMeta {
	override fun shouldLoad(): Boolean {
		return FabricLoader.getInstance().isModLoaded("wildfire_gender")
	}

}
