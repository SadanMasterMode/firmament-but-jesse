package moe.nea.jesse.events

import moe.nea.jesse.keybindings.GenericInputAction
import moe.nea.jesse.keybindings.InputModifiers
import moe.nea.jesse.keybindings.SavedKeyBinding

data class WorldKeyboardEvent(val action: GenericInputAction, val modifiers: InputModifiers) : JesseEvent.Cancellable() {
	fun matches(keyBinding: SavedKeyBinding, atLeast: Boolean = false): Boolean {
		return keyBinding.matches(action, modifiers, atLeast)
	}

	companion object : JesseEventBus<WorldKeyboardEvent>()
}
