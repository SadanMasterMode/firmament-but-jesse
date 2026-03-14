package moe.nea.jesse.features

import moe.nea.jesse.events.JesseEvent
import moe.nea.jesse.events.subscription.Subscription
import moe.nea.jesse.events.subscription.SubscriptionList
import moe.nea.jesse.util.ErrorUtil
import moe.nea.jesse.util.compatloader.ICompatMeta

object FeatureManager {

	fun subscribeEvents() {
		SubscriptionList.allLists.forEach { list ->
			if (ICompatMeta.shouldLoad(list.javaClass.name))
				ErrorUtil.catch("Error while loading events from $list") {
					list.provideSubscriptions {
						subscribeSingleEvent(it)
					}
				}
		}
	}

	private fun <T : JesseEvent> subscribeSingleEvent(it: Subscription<T>) {
		it.eventBus.subscribe(false, "${it.owner.javaClass.simpleName}:${it.methodName}", it.invoke)
	}
}
