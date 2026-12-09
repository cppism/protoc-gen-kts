@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
package kts.complex
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.*
@Serializable enum class Enumeration (
  val value: Int,
) {
  UNSPECIFIED(0),
  VALUE_ONE(1),
  VALUE_TWO(2),
}
@Serializable data class Collections(
  @ProtoNumber(1) @ProtoType(ProtoIntegerType.DEFAULT) val repeatedField: List<Int>? = null,
  @ProtoNumber(2) val mapField: Map<Int, String>? = null,
) {
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as Collections
    return repeatedField?.equals(other.repeatedField) ?: (other.repeatedField === null) &&
      mapField?.equals(other.mapField) ?: (other.mapField === null)
  }
  override fun hashCode(): Int {
    var hashCode = (repeatedField?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (mapField?.hashCode() ?: 0)
    return hashCode
  }
}
@Serializable data class Message(
  @ProtoNumber(1) val nested: kts.complex.Message.NestedMessage? = null,
  @ProtoOneOf val message: OneOfMessage? = null,
) {
  @Serializable class NestedMessage(
  ) {
    override fun equals(other: Any?): Boolean {
      if (this === other) return true
      if (javaClass != other?.javaClass) return false
      other as NestedMessage
      return true
    }
    override fun hashCode(): Int {
      return 0
    }
  }
  @Serializable sealed interface OneOfMessage {
    @Serializable data class PlainText(
      @ProtoNumber(2) val plainText: String,
    ) : OneOfMessage
    @Serializable data class Encoded(
      @ProtoNumber(3) val encoded: ByteArray,
    ) : OneOfMessage
  }
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as Message
    return nested?.equals(other.nested) ?: (other.nested === null) &&
      message?.equals(other.message) ?: (other.message === null)
  }
  override fun hashCode(): Int {
    var hashCode = (nested?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (message?.hashCode() ?: 0)
    return hashCode
  }
}
