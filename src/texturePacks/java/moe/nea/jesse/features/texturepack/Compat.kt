package moe.nea.jesse.features.texturepack

import moe.nea.jesse.util.compatloader.CompatMeta
import moe.nea.jesse.util.compatloader.ICompatMeta

@CompatMeta
object Compat : ICompatMeta {
	override fun shouldLoad(): Boolean {
		return true
	}
}
