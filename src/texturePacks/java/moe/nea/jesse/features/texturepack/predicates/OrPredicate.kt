
package moe.nea.jesse.features.texturepack.predicates

import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import moe.nea.jesse.features.texturepack.CustomModelOverrideParser
import moe.nea.jesse.features.texturepack.JesseModelPredicate
import moe.nea.jesse.features.texturepack.JesseModelPredicateParser
import net.minecraft.world.item.ItemStack

class OrPredicate(val children: Array<JesseModelPredicate>) : JesseModelPredicate {
    override fun test(stack: ItemStack): Boolean {
        return children.any { it.test(stack) }
    }

    object Parser : JesseModelPredicateParser {
        override fun parse(jsonElement: JsonElement): JesseModelPredicate {
            val children =
                (jsonElement as JsonArray)
                    .flatMap {
	                    CustomModelOverrideParser.parsePredicates(it as JsonObject)
                    }
                    .toTypedArray()
            return OrPredicate(children)
        }

    }
}
