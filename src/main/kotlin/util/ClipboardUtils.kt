

package moe.nea.jesse.util

import moe.nea.jesse.Jesse

object ClipboardUtils {
    fun setTextContent(string: String) {
        try {
            MC.keyboard.clipboard = string.ifEmpty { " " }
        } catch (e: Exception) {
            Jesse.logger.error("Could not write clipboard", e)
        }
    }

    fun getTextContents(): String {
        try {
            return MC.keyboard.clipboard ?: ""
        } catch (e: Exception) {
            Jesse.logger.error("Could not read clipboard", e)
            return ""
        }
    }
}
