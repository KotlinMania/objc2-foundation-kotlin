// port-lint: source decimal.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout

/**
 * A structure representing a base-10 number.
 */
data class NSDecimal(
    var inner: Int = 0,
    val mantissa: UShortArray = UShortArray(8),
) {
    companion object {
        const val ENCODING: String = "{?=b8b4b1b1b18[8S]}"
        const val ENCODING_REF: String = "^{?=b8b4b1b1b18[8S]}"

        internal fun typeLayout(): TypeLayout<NSDecimal> =
            object : TypeLayout<NSDecimal> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 20L

                override fun readNative(addr: Long): NSDecimal =
                    NSDecimal(
                        PrimitiveLayouts.I32.readNative(addr),
                        PrimitiveArrayLayouts.uShortArray(8).readNative(addr + 4L),
                    )

                override fun writeNative(addr: Long, value: NSDecimal) {
                    PrimitiveLayouts.I32.writeNative(addr, value.inner)
                    PrimitiveArrayLayouts.uShortArray(8).writeNative(addr + 4L, value.mantissa)
                }

                override fun readBytes(buf: ByteArray, offset: Int): NSDecimal =
                    NSDecimal(
                        PrimitiveLayouts.I32.readBytes(buf, offset),
                        PrimitiveArrayLayouts.uShortArray(8).readBytes(buf, offset + 4),
                    )

                override fun writeBytes(buf: ByteArray, offset: Int, value: NSDecimal) {
                    PrimitiveLayouts.I32.writeBytes(buf, offset, value.inner)
                    PrimitiveArrayLayouts.uShortArray(8).writeBytes(buf, offset + 4, value.mantissa)
                }
            }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is NSDecimal) return false
        return inner == other.inner && mantissa.contentEquals(other.mantissa)
    }

    override fun hashCode(): Int = 31 * inner.hashCode() + mantissa.contentHashCode()
}
