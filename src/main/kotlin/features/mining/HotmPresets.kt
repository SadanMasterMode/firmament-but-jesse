package moe.nea.jesse.features.mining

import me.shedaniel.math.Rectangle
import kotlinx.serialization.Serializable
import kotlin.time.Duration.Companion.seconds
import net.minecraft.world.level.block.Blocks
import net.minecraft.client.input.MouseButtonEvent
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.item.Items
import net.minecraft.world.inventory.ChestMenu
import net.minecraft.world.inventory.Slot
import net.minecraft.network.chat.Component
import moe.nea.jesse.Jesse
import moe.nea.jesse.annotations.Subscribe
import moe.nea.jesse.commands.thenExecute
import moe.nea.jesse.events.ChestInventoryUpdateEvent
import moe.nea.jesse.events.CommandEvent
import moe.nea.jesse.events.ScreenChangeEvent
import moe.nea.jesse.events.SlotRenderEvents
import moe.nea.jesse.mixins.accessor.AccessorHandledScreen
import moe.nea.jesse.util.ClipboardUtils
import moe.nea.jesse.util.MC
import moe.nea.jesse.util.TemplateUtil
import moe.nea.jesse.util.TimeMark
import moe.nea.jesse.util.accessors.castAccessor
import moe.nea.jesse.util.customgui.CustomGui
import moe.nea.jesse.util.customgui.customGui
import moe.nea.jesse.util.mc.CommonTextures
import moe.nea.jesse.util.mc.SlotUtils.clickRightMouseButton
import moe.nea.jesse.util.mc.displayNameAccordingToNbt
import moe.nea.jesse.util.render.drawGuiTexture
import moe.nea.jesse.util.unformattedString
import moe.nea.jesse.util.useMatch

object HotmPresets {
	val SHARE_PREFIX = "FIRMHOTM/"

	@Serializable
	data class HotmPreset(
		val perks: List<PerkPreset>,
	)

	@Serializable
	data class PerkPreset(val perkName: String)

	var hotmCommandSent = TimeMark.farPast()
	val hotmInventoryName = "Heart of the Mountain"

	@Subscribe
	fun onScreenOpen(event: ScreenChangeEvent) {
		val title = event.new?.title?.unformattedString
		if (title != hotmInventoryName) return
		val screen = event.new as? AbstractContainerScreen<*> ?: return
		val oldHandler = (event.old as? AbstractContainerScreen<*>)?.customGui
		if (oldHandler is HotmScrollPrompt) {
			event.new.customGui = oldHandler
			oldHandler.setNewScreen(screen)
			return
		}
		if (hotmCommandSent.passedTime() > 5.seconds) return
		hotmCommandSent = TimeMark.farPast()
		screen.customGui = HotmScrollPrompt(screen)
	}

	class HotmScrollPrompt(var screen: AbstractContainerScreen<*>) : CustomGui() {
		var bounds = Rectangle(
			0, 0, 0, 0
		)

		fun setNewScreen(screen: AbstractContainerScreen<*>) {
			this.screen = screen
			onInit()
			hasScrolled = false
		}

		override fun render(drawContext: GuiGraphics, delta: Float, mouseX: Int, mouseY: Int) {
			drawContext.drawGuiTexture(
				CommonTextures.genericWidget(),
				bounds.x, bounds.y,
				bounds.width,
				bounds.height,
			)
			drawContext.drawCenteredString(
				MC.font,
				if (hasAll) {
					Component.translatable("jesse.hotmpreset.copied")
				} else if (!hasScrolled) {
					Component.translatable("jesse.hotmpreset.scrollprompt")
				} else {
					Component.translatable("jesse.hotmpreset.scrolled")
				},
				bounds.centerX,
				bounds.centerY - 5,
				-1
			)
		}


		var hasScrolled = false
		var hasAll = false

		override fun mouseClick(click: MouseButtonEvent, doubled: Boolean): Boolean {
			if (!hasScrolled) {
				val slot = screen.menu.getSlot(8)
				println("Clicking ${slot.item}")
				slot.clickRightMouseButton(screen.menu)
			}
			hasScrolled = true
			return super.mouseClick(click, doubled)
		}

		override fun shouldDrawForeground(): Boolean {
			return false
		}

		override fun getBounds(): List<Rectangle> {
			return listOf(bounds)
		}

		override fun onInit() {
			bounds = Rectangle(
				screen.width / 2 - 150,
				screen.height / 2 - 100,
				300, 200
			)
			val screen = screen.castAccessor()
			screen.x_Jesse = bounds.x
			screen.y_Jesse = bounds.y
			screen.backgroundWidth_Jesse = bounds.width
			screen.backgroundHeight_Jesse = bounds.height
		}

		override fun moveSlot(slot: Slot) {
			slot.x = -10000
		}

		val coveredRows = mutableSetOf<Int>()
		val unlockedPerks = mutableSetOf<String>()
		val allRows = (1..10).toSet()

		fun onNewItems(event: ChestInventoryUpdateEvent) {
			val handler = screen.menu as? ChestMenu ?: return
			for (it in handler.slots) {
				if (it.container is Inventory) continue
				val stack = it.item
				val name = stack.displayNameAccordingToNbt.unformattedString
				tierRegex.useMatch(name) {
					coveredRows.add(group("tier").toInt())
				}
				if (stack.item == Items.DIAMOND
					|| stack.item == Items.EMERALD
					|| stack.item == Blocks.EMERALD_BLOCK.asItem()
				) {
					unlockedPerks.add(name)
				}
			}
			if (allRows == coveredRows) {
				ClipboardUtils.setTextContent(
					TemplateUtil.encodeTemplate(
					SHARE_PREFIX, HotmPreset(
					unlockedPerks.map { PerkPreset(it) }
				)))
				hasAll = true
			}
		}
	}

	val tierRegex = "Tier (?<tier>[0-9]+)".toPattern()
	var highlightedPerks: Set<String> = emptySet()

	@Subscribe
	fun onSlotUpdates(event: ChestInventoryUpdateEvent) {
		val customGui = (event.inventory as? AbstractContainerScreen<*>)?.customGui
		if (customGui is HotmScrollPrompt) {
			customGui.onNewItems(event)
		}
	}

	@Subscribe
	fun resetOnScreen(event: ScreenChangeEvent) {
		if (event.new != null && event.new.title.unformattedString != hotmInventoryName) {
			highlightedPerks = emptySet()
		}
	}

	@Subscribe
	fun onSlotRender(event: SlotRenderEvents.Before) {
		if (hotmInventoryName == MC.screenName
			&& event.slot.item.displayNameAccordingToNbt.unformattedString in highlightedPerks
		) {
			event.highlight((Jesse.identifier("hotm_perk_preset")))
		}
	}

	@Subscribe
	fun onCommand(event: CommandEvent.SubCommand) {
		event.subcommand("exporthotm") {
			thenExecute {
				hotmCommandSent = TimeMark.now()
				MC.sendCommand("hotm")
				source.sendFeedback(Component.translatable("jesse.hotmpreset.openinghotm"))
			}
		}
		event.subcommand("importhotm") {
			thenExecute {
				val template =
					TemplateUtil.maybeDecodeTemplate<HotmPreset>(SHARE_PREFIX, ClipboardUtils.getTextContents())
				if (template == null) {
					source.sendFeedback(Component.translatable("jesse.hotmpreset.failedimport"))
				} else {
					highlightedPerks = template.perks.mapTo(mutableSetOf()) { it.perkName }
					source.sendFeedback(Component.translatable("jesse.hotmpreset.okayimport"))
					MC.sendCommand("hotm")
				}
			}
		}
	}

}
