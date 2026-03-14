package moe.nea.jesse.impl.v1

import java.util.Collections
import java.util.Optional
import net.fabricmc.loader.api.FabricLoader
import kotlin.jvm.optionals.getOrNull
import net.minecraft.world.item.ItemStack
import moe.nea.jesse.Jesse
import moe.nea.jesse.api.v1.JesseAPI
import moe.nea.jesse.api.v1.JesseExtension
import moe.nea.jesse.api.v1.JesseItemWidget
import moe.nea.jesse.features.items.recipes.ItemList
import moe.nea.jesse.repo.ExpensiveItemCacheApi
import moe.nea.jesse.util.MC
import moe.nea.jesse.util.intoOptional

object JesseAPIImpl : JesseAPI() {
	@JvmField
	val INSTANCE: JesseAPI = JesseAPIImpl

	private val _extensions = mutableListOf<JesseExtension>()
	override fun getExtensions(): List<JesseExtension> {
		return Collections.unmodifiableList(_extensions)
	}

	@OptIn(ExpensiveItemCacheApi::class)
	override fun getHoveredItemWidget(): Optional<JesseItemWidget> {
		val mouse = MC.instance.mouseHandler
		val window = MC.window
		val xpos = mouse.getScaledXPos(window)
		val ypos = mouse.getScaledYPos(window)
		val widget = MC.screen
			?.getChildAt(xpos, ypos)
			?.getOrNull()
		if (widget is JesseItemWidget) return widget.intoOptional()
		val itemListStack = ItemList.findStackUnder(xpos.toInt(), ypos.toInt())
		if (itemListStack != null)
			return object : JesseItemWidget {
				override fun getPlacement(): JesseItemWidget.Placement {
					return JesseItemWidget.Placement.ITEM_LIST
				}

				override fun getItemStack(): ItemStack {
					return itemListStack.second.asImmutableItemStack()
				}

				override fun getSkyBlockId(): String {
					return itemListStack.second.skyblockId.neuItem
				}

			}.intoOptional()
		return Optional.empty()
	}

	fun loadExtensions() {
		for (container in FabricLoader.getInstance()
			.getEntrypointContainers(JesseExtension.ENTRYPOINT_NAME, JesseExtension::class.java)) {
			Jesse.logger.info("Loading extension ${container.entrypoint} from ${container.provider.metadata.name}")
			loadExtension(container.entrypoint)
		}
		extensions.forEach { it.onLoad() }
	}

	fun loadExtension(entrypoint: JesseExtension) {
		_extensions.add(entrypoint)
	}
}
