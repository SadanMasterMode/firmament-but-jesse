package moe.nea.jesse.gui.config

import com.google.auto.service.AutoService
import net.minecraft.client.gui.screens.Screen

@AutoService(JesseConfigScreenProvider::class)
class BuiltInConfigScreenProvider : JesseConfigScreenProvider {
    override val key: String
        get() = "builtin"

    override fun open(search: String?, parent: Screen?): Screen {
        return AllConfigsGui.makeBuiltInScreen(parent)
    }
}
