package moe.nea.jesse.features.texturepack

import com.google.gson.JsonObject
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import moe.nea.jesse.features.texturepack.predicates.AndPredicate
import moe.nea.jesse.util.json.intoGson

object JesseRootPredicateSerializer : KSerializer<JesseModelPredicate> {
	val delegateSerializer = kotlinx.serialization.json.JsonObject.serializer()
	override val descriptor: SerialDescriptor
		get() = SerialDescriptor("JesseModelRootPredicate", delegateSerializer.descriptor)

	override fun deserialize(decoder: Decoder): JesseModelPredicate {
		val json = decoder.decodeSerializableValue(delegateSerializer).intoGson() as JsonObject
		return AndPredicate(CustomModelOverrideParser.parsePredicates(json).toTypedArray())
	}

	override fun serialize(encoder: Encoder, value: JesseModelPredicate) {
		TODO("Cannot serialize jesse predicates")
	}
}
