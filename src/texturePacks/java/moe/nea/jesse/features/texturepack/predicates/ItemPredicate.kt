
package moe.nea.jesse.features.texturepack.predicates

import com.google.gson.JsonElement
import com.google.gson.JsonPrimitive
import moe.nea.jesse.features.texturepack.JesseModelPredicate
import moe.nea.jesse.features.texturepack.JesseModelPredicateParser
import kotlin.jvm.optionals.getOrNull
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.resources.ResourceKey
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import moe.nea.jesse.util.MC

class ItemPredicate(
    val item: Item
) : JesseModelPredicate {
    override fun test(stack: ItemStack): Boolean {
        return stack.`is`(item)
    }

    object Parser : JesseModelPredicateParser {
        override fun parse(jsonElement: JsonElement): ItemPredicate? {
            if (jsonElement is JsonPrimitive && jsonElement.isString) {
                val itemKey = ResourceKey.create(Registries.ITEM,
                                             Identifier.tryParse(jsonElement.asString)
                                                 ?: return null)
                return ItemPredicate(MC.defaultItems.get(itemKey).getOrNull()?.value() ?: return null)
            }
            return null
        }
    }
}
