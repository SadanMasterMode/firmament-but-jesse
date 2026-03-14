package moe.nea.jesse.features.inventory

import moe.nea.jesse.annotations.Subscribe
import moe.nea.jesse.events.HandledScreenKeyPressedEvent
import moe.nea.jesse.repo.ExpensiveItemCacheApi
import moe.nea.jesse.repo.HypixelStaticData
import moe.nea.jesse.repo.ItemCache.asItemStack
import moe.nea.jesse.repo.ItemCache.isBroken
import moe.nea.jesse.repo.RepoManager
import moe.nea.jesse.util.MC
import moe.nea.jesse.util.asBazaarStock
import moe.nea.jesse.util.data.Config
import moe.nea.jesse.util.data.ManagedConfig
import moe.nea.jesse.util.focusedItemStack
import moe.nea.jesse.util.skyBlockId
import moe.nea.jesse.util.skyblock.SBItemUtil.getSearchName

object ItemHotkeys {
	@Config
	object TConfig : ManagedConfig("item-hotkeys", Category.INVENTORY) {
		val openGlobalTradeInterface by keyBindingWithDefaultUnbound("global-trade-interface")
	}

	@OptIn(ExpensiveItemCacheApi::class)
	@Subscribe
	fun onHandledInventoryPress(event: HandledScreenKeyPressedEvent) {
		if (!event.matches(TConfig.openGlobalTradeInterface)) {
			return
		}
		var item = event.screen.focusedItemStack ?: return
		val skyblockId = item.skyBlockId ?: return
		item = RepoManager.getNEUItem(skyblockId)?.asItemStack()?.takeIf { !it.isBroken } ?: item
		if (HypixelStaticData.hasBazaarStock(skyblockId.asBazaarStock)) {
			MC.sendCommand("bz ${item.getSearchName()}")
		} else if (HypixelStaticData.hasAuctionHouseOffers(skyblockId)) {
			MC.sendCommand("ahs ${item.getSearchName()}")
		} else {
			return
		}
		event.cancel()
	}

}
