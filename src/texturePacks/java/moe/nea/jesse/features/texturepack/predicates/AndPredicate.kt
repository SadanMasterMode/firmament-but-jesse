package moe.nea.jesse.features.texturepack.predicates

import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import net.minecraft.world.entity.LivingEntity
import moe.nea.jesse.features.texturepack.CustomModelOverrideParser
import moe.nea.jesse.features.texturepack.JesseModelPredicate
import moe.nea.jesse.features.texturepack.JesseModelPredicateParser
import net.minecraft.world.item.ItemStack

class AndPredicate(val children: Array<JesseModelPredicate>) : JesseModelPredicate {
	override fun test(stack: ItemStack, holder: LivingEntity?): Boolean {
		return children.all { it.test(stack, holder) }
	}

    object Parser : JesseModelPredicateParser {
        override fun parse(jsonElement: JsonElement): JesseModelPredicate {
            val children =
                (jsonElement as JsonArray)
                    .flatMap {
	                    CustomModelOverrideParser.parsePredicates(it as JsonObject)
                    }
                    .toTypedArray()
            return AndPredicate(children)
        }

    }
}
