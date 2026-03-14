package moe.nea.jesse.util.render

import moe.nea.jesse.annotations.Subscribe
import moe.nea.jesse.events.DebugInstantiateEvent

object JesseShaders {

	@Subscribe
	fun debugLoad(event: DebugInstantiateEvent) {
		// TODO: do i still need to work with shaders like this?
	}
}
