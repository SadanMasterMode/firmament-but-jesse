
package moe.nea.jesse.features.texturepack

import com.google.gson.JsonElement

interface JesseModelPredicateParser {
    fun parse(jsonElement: JsonElement): JesseModelPredicate?
}
