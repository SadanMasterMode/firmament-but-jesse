package moe.nea.jesse.util.mc

import net.minecraft.resources.Identifier

interface IntrospectableItemModelManager {
	fun hasModel_jesse(identifier: Identifier): Boolean
}
