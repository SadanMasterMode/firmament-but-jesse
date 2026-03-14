package moe.nea.jesse.gui.config.storage

import com.google.gson.JsonElement

interface JsonPointer {
	fun get(): JsonElement
	fun set(value: JsonElement)
}
