@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
package kts.scalar
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.*
@Deprecated("Deprecated in proto") @Serializable enum class EnumOptions (
  val value: Int,
) {
  DEFAULT_ENUM_VALUE(0),
  @Deprecated("Deprecated in proto") CUSTOM_ENUM_VALUE(1),
}
@Deprecated("Deprecated in proto") @Serializable data class MessageOptions(
  @ProtoNumber(1) @ProtoType(ProtoIntegerType.DEFAULT) val value: Int? = null,
) {
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as MessageOptions
    return value?.equals(other.value) ?: (other.value === null)
  }
  override fun hashCode(): Int {
    return (value?.hashCode() ?: 0)
  }
}
@Serializable data class FieldsOptions(
  @ProtoNumber(1) @ProtoType(ProtoIntegerType.DEFAULT) val someField: Int? = null,
  @Deprecated("Deprecated in proto") @ProtoNumber(2) @ProtoType(ProtoIntegerType.DEFAULT) val deprecatedField: Int? = null,
  @ProtoOneOf val value: OneOfValue? = null,
) {
  @Serializable sealed interface OneOfValue {
    @Serializable data class FirstCase(
      @ProtoNumber(3) @ProtoType(ProtoIntegerType.DEFAULT) val firstCase: Int,
    ) : OneOfValue
    @Serializable data class DeprecatedCase(
      @Deprecated("Deprecated in proto") @ProtoNumber(4) @ProtoType(ProtoIntegerType.DEFAULT) val deprecatedCase: Int,
    ) : OneOfValue
  }
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as FieldsOptions
    return someField?.equals(other.someField) ?: (other.someField === null) &&
      deprecatedField?.equals(other.deprecatedField) ?: (other.deprecatedField === null) &&
      value?.equals(other.value) ?: (other.value === null)
  }
  override fun hashCode(): Int {
    var hashCode = (someField?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (deprecatedField?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (value?.hashCode() ?: 0)
    return hashCode
  }
}
