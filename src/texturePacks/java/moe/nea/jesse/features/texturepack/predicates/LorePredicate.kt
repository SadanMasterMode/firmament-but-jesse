
package moe.nea.jesse.features.texturepack.predicates

import com.google.gson.JsonElement
import moe.nea.jesse.features.texturepack.JesseModelPredicate
import moe.nea.jesse.features.texturepack.JesseModelPredicateParser
import moe.nea.jesse.features.texturepack.StringMatcher
import net.minecraft.world.item.ItemStack
import moe.nea.jesse.util.mc.loreAccordingToNbt

class LorePredicate(val matcher: StringMatcher) : JesseModelPredicate {
    object Parser : JesseModelPredicateParser {
        override fun parse(jsonElement: JsonElement): JesseModelPredicate {
            return LorePredicate(StringMatcher.parse(jsonElement))
        }
    }

    override fun test(stack: ItemStack): Boolean {
        val lore = stack.loreAccordingToNbt
        return lore.any { matcher.matches(it) }
    }
}
