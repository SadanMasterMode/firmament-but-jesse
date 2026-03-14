
package moe.nea.jesse.features.texturepack.predicates

import com.google.gson.JsonElement
import moe.nea.jesse.features.texturepack.JesseModelPredicate
import moe.nea.jesse.features.texturepack.JesseModelPredicateParser
import net.minecraft.world.item.ItemStack

object AlwaysPredicate : JesseModelPredicate {
    override fun test(stack: ItemStack): Boolean {
        return true
    }

    object Parser : JesseModelPredicateParser {
        override fun parse(jsonElement: JsonElement): JesseModelPredicate {
            return AlwaysPredicate
        }
    }
}
