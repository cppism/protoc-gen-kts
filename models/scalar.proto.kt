@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
package kts.scalar
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.*
@Serializable data class Decimal(
  @ProtoNumber(1) val floatValue: Float? = null,
  @ProtoNumber(2) val doubleValue: Double? = null,
) {
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as Decimal
    return floatValue?.equals(other.floatValue) ?: (other.floatValue === null) &&
      doubleValue?.equals(other.doubleValue) ?: (other.doubleValue === null)
  }
  override fun hashCode(): Int {
    var hashCode = (floatValue?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (doubleValue?.hashCode() ?: 0)
    return hashCode
  }
}
@Serializable data class Integer(
  @ProtoNumber(1) @ProtoType(ProtoIntegerType.DEFAULT) val signedVariableInt32: Int? = null,
  @ProtoNumber(2) @ProtoType(ProtoIntegerType.DEFAULT) val signedVariableInt64: Long? = null,
  @ProtoNumber(5) @ProtoType(ProtoIntegerType.SIGNED) val signedZigzagInt32: Int? = null,
  @ProtoNumber(6) @ProtoType(ProtoIntegerType.SIGNED) val signedZigzagInt64: Long? = null,
  @ProtoNumber(7) @ProtoType(ProtoIntegerType.FIXED) val unsignedFixedInt32: UInt? = null,
  @ProtoNumber(8) @ProtoType(ProtoIntegerType.FIXED) val unsignedFixedInt64: ULong? = null,
) {
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as Integer
    return signedVariableInt32?.equals(other.signedVariableInt32) ?: (other.signedVariableInt32 === null) &&
      signedVariableInt64?.equals(other.signedVariableInt64) ?: (other.signedVariableInt64 === null) &&
      signedZigzagInt32?.equals(other.signedZigzagInt32) ?: (other.signedZigzagInt32 === null) &&
      signedZigzagInt64?.equals(other.signedZigzagInt64) ?: (other.signedZigzagInt64 === null) &&
      unsignedFixedInt32?.equals(other.unsignedFixedInt32) ?: (other.unsignedFixedInt32 === null) &&
      unsignedFixedInt64?.equals(other.unsignedFixedInt64) ?: (other.unsignedFixedInt64 === null)
  }
  override fun hashCode(): Int {
    var hashCode = (signedVariableInt32?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (signedVariableInt64?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (signedZigzagInt32?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (signedZigzagInt64?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (unsignedFixedInt32?.hashCode() ?: 0)
    hashCode = 31 * hashCode + (unsignedFixedInt64?.hashCode() ?: 0)
    return hashCode
  }
}
@Serializable data class Logical(
  @ProtoNumber(1) val boolean: Boolean? = null,
) {
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as Logical
    return boolean?.equals(other.boolean) ?: (other.boolean === null)
  }
  override fun hashCode(): Int {
    return (boolean?.hashCode() ?: 0)
  }
}
@Serializable data class Sequence(
  @ProtoNumber(1) val bytesSequence: ByteArray? = null,
  @ProtoNumber(2) val charsSequence: String? = null,
) {
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (javaClass != other?.javaClass) return false
    other as Sequence
    return bytesSequence?.contentEquals(other.bytesSequence) ?: (other.bytesSequence === null) &&
      charsSequence?.equals(other.charsSequence) ?: (other.charsSequence === null)
  }
  override fun hashCode(): Int {
    var hashCode = (bytesSequence?.contentHashCode() ?: 0)
    hashCode = 31 * hashCode + (charsSequence?.hashCode() ?: 0)
    return hashCode
  }
}
