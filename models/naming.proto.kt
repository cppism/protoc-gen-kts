@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
package kts.package_name
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.*
@Serializable enum class EnumerationName (
  val value: Int,
) {
  ENUM_VALUE_NAME(0),
}
@Serializable data class MessageName(
  @ProtoNumber(1) @ProtoType(ProtoIntegerType.DEFAULT) val scalarFieldName: Int? = null,
  @ProtoOneOf val oneOfFieldName: OneOfOneOfFieldName? = null,
) {
  @Serializable sealed interface OneOfOneOfFieldName {
    @Serializable data class IsoStringField(
      @ProtoNumber(2) val isoStringField: String,
    ) : OneOfOneOfFieldName
    @Serializable data class LinuxTimestampField(
      @ProtoNumber(3) @ProtoType(ProtoIntegerType.DEFAULT) val linuxTimestampField: Long,
    ) : OneOfOneOfFieldName
  }
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as MessageName
    return scalarFieldName?.equals(other.scalarFieldName) ?: (other.scalarFieldName === null) &&
      oneOfFieldName?.equals(other.oneOfFieldName) ?: (other.oneOfFieldName === null)
  }
  override fun hashCode(): Int {
    var hashCode = (scalarFieldName?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (oneOfFieldName?.hashCode() ?: 0)
    return hashCode
  }
}
