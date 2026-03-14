
package moe.nea.jesse.events.subscription

import moe.nea.jesse.events.JesseEvent
import moe.nea.jesse.events.JesseEventBus


data class Subscription<T : JesseEvent>(
    val owner: Any,
    val invoke: (T) -> Unit,
    val eventBus: JesseEventBus<T>,
    val methodName: String,
)
