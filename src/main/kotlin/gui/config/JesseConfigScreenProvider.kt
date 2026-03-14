package moe.nea.jesse.gui.config

import net.minecraft.client.gui.screens.Screen
import moe.nea.jesse.util.compatloader.CompatLoader

interface JesseConfigScreenProvider {
	val key: String
	val isEnabled: Boolean get() = true

	fun open(search: String?, parent: Screen?): Screen

	companion object : CompatLoader<JesseConfigScreenProvider>(JesseConfigScreenProvider::class) {
		val providers by lazy {
			allValidInstances
				.filter { it.isEnabled }
				.sortedWith(
					Comparator
						.comparing<JesseConfigScreenProvider, Boolean>({ it.key == "builtin" })
						.reversed()
						.then(Comparator.comparing({ it.key }))
				).toList()
		}
	}
}
