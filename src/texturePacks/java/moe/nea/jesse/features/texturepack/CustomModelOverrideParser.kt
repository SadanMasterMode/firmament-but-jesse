package moe.nea.jesse.features.texturepack

import com.google.gson.JsonObject
import com.mojang.datafixers.util.Pair
import com.mojang.serialization.Codec
import com.mojang.serialization.DataResult
import com.mojang.serialization.Decoder
import com.mojang.serialization.DynamicOps
import com.mojang.serialization.Encoder
import net.minecraft.client.renderer.item.ItemModels
import net.minecraft.world.item.ItemStack
import net.minecraft.resources.Identifier
import moe.nea.jesse.Jesse
import moe.nea.jesse.annotations.Subscribe
import moe.nea.jesse.events.FinalizeResourceManagerEvent
import moe.nea.jesse.features.texturepack.predicates.AndPredicate
import moe.nea.jesse.features.texturepack.predicates.CastPredicate
import moe.nea.jesse.features.texturepack.predicates.DisplayNamePredicate
import moe.nea.jesse.features.texturepack.predicates.ExtraAttributesPredicate
import moe.nea.jesse.features.texturepack.predicates.GenericComponentPredicate
import moe.nea.jesse.features.texturepack.predicates.ItemPredicate
import moe.nea.jesse.features.texturepack.predicates.LorePredicate
import moe.nea.jesse.features.texturepack.predicates.NotPredicate
import moe.nea.jesse.features.texturepack.predicates.OrPredicate
import moe.nea.jesse.features.texturepack.predicates.PetPredicate
import moe.nea.jesse.features.texturepack.predicates.PullingPredicate
import moe.nea.jesse.features.texturepack.predicates.SkullPredicate
import moe.nea.jesse.util.json.KJsonOps

object CustomModelOverrideParser {

	val LEGACY_CODEC: Codec<JesseModelPredicate> =
		Codec.of(
			Encoder.error("cannot encode legacy jesse model predicates"),
			object : Decoder<JesseModelPredicate> {
				override fun <T : Any?> decode(
					ops: DynamicOps<T>,
					input: T
				): DataResult<Pair<JesseModelPredicate, T>> {
					try {
						val pred = Jesse.json.decodeFromJsonElement(
							JesseRootPredicateSerializer,
							ops.convertTo(KJsonOps.INSTANCE, input))
						return DataResult.success(Pair.of(pred, ops.empty()))
					} catch (ex: Exception) {
						return DataResult.error { "Could not deserialize ${ex.message}" }
					}
				}
			}
		)

	val predicateParsers = mutableMapOf<Identifier, JesseModelPredicateParser>()


	fun registerPredicateParser(name: String, parser: JesseModelPredicateParser) {
		predicateParsers[Identifier.fromNamespaceAndPath("jesse", name)] = parser
	}

	init {
		registerPredicateParser("display_name", DisplayNamePredicate.Parser)
		registerPredicateParser("lore", LorePredicate.Parser)
		registerPredicateParser("all", AndPredicate.Parser)
		registerPredicateParser("any", OrPredicate.Parser)
		registerPredicateParser("not", NotPredicate.Parser)
		registerPredicateParser("item", ItemPredicate.Parser)
		registerPredicateParser("extra_attributes", ExtraAttributesPredicate.Parser)
		registerPredicateParser("pet", PetPredicate.Parser)
		registerPredicateParser("component", GenericComponentPredicate.Parser)
		registerPredicateParser("skull", SkullPredicate.Parser)
	}

	private val neverPredicate = listOf(
		object : JesseModelPredicate {
			override fun test(stack: ItemStack): Boolean {
				return false
			}
		}
	)

	fun parsePredicates(predicates: JsonObject?): List<JesseModelPredicate> {
		if (predicates == null) return neverPredicate
		val parsedPredicates = mutableListOf<JesseModelPredicate>()
		for (predicateName in predicates.keySet()) {
			if (predicateName == "cast") { // 1.21.4
				parsedPredicates.add(CastPredicate.Parser.parse(predicates[predicateName]) ?: return neverPredicate)
			}
			if (predicateName == "pull") {
				parsedPredicates.add(PullingPredicate.Parser.parse(predicates[predicateName]) ?: return neverPredicate)
			}
			if (predicateName == "pulling") {
				parsedPredicates.add(PullingPredicate.AnyPulling)
			}
			if (!predicateName.startsWith("jesse:")) continue
			val identifier = Identifier.parse(predicateName)
			val parser = predicateParsers[identifier] ?: return neverPredicate
			val parsedPredicate = parser.parse(predicates[predicateName]) ?: return neverPredicate
			parsedPredicates.add(parsedPredicate)
		}
		return parsedPredicates
	}

	@JvmStatic
	fun parseCustomModelOverrides(jsonObject: JsonObject): Array<JesseModelPredicate>? {
		val predicates = (jsonObject["predicate"] as? JsonObject) ?: return null
		val parsedPredicates = parsePredicates(predicates)
		if (parsedPredicates.isEmpty())
			return null
		return parsedPredicates.toTypedArray()
	}

	@Subscribe
	fun finalizeResources(event: FinalizeResourceManagerEvent) {
		ItemModels.ID_MAPPER.put(
			Jesse.identifier("predicates/legacy"),
			PredicateModel.Unbaked.CODEC
		)
		ItemModels.ID_MAPPER.put(
			Jesse.identifier("head_model"),
			HeadModelChooser.Unbaked.CODEC
		)
	}

}
