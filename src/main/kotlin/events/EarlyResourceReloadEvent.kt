
package moe.nea.jesse.events

import java.util.concurrent.Executor
import net.minecraft.server.packs.resources.ResourceManager

data class EarlyResourceReloadEvent(val resourceManager: ResourceManager, val preparationExecutor: Executor) :
    JesseEvent() {
    companion object : JesseEventBus<EarlyResourceReloadEvent>()
}
