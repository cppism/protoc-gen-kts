@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
package kts.oneof
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.*
@Serializable data class Container(
  @ProtoOneOf val value: OneOfValue? = null,
) {
  @Serializable class Inside(
  ) {
    override fun equals(other: Any?): Boolean {
      if (this === other) return true
      if (javaClass != other?.javaClass) return false
      other as Inside
      return true
    }
    override fun hashCode(): Int {
      return 0
    }
  }
  @Serializable sealed interface OneOfValue {
    @Serializable data class Inside(
      @ProtoNumber(1) val inside: kts.oneof.Container.Inside,
    ) : OneOfValue
    @Serializable data class Outside(
      @ProtoNumber(2) val outside: kts.oneof.Outside,
    ) : OneOfValue
  }
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as Container
    return value?.equals(other.value) ?: (other.value === null)
  }
  override fun hashCode(): Int {
    var hashCode = (value?.hashCode() ?: 0)
    return hashCode
  }
}
@Serializable class Outside(
) {
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as Outside
    return true
  }
  override fun hashCode(): Int {
    return 0
  }
}
