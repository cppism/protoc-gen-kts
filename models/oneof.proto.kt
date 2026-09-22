package kts.oneof
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.*
@Serializable data class Container(
  @ProtoOneOf val value: IValue? = null,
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
  @Serializable sealed interface IValue {
    @Serializable data class Inside (
      @ProtoNumber(1) val value: kts.oneof.Container.Inside = kts.oneof.Container.Inside(),
    ) : IValue
    @Serializable data class Outside (
      @ProtoNumber(2) val value: kts.oneof.Outside = kts.oneof.Outside(),
    ) : IValue
  }
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as Container
    return value?.equals(other.value) ?: (other.value === null)
  }
  override fun hashCode(): Int {
    var result = (value?.hashCode() ?: 0)
    return result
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
