// port-lint: source fast_enumeration_state.rs
package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout

/**
 * State structure used during fast enumeration.
 */
data class NSFastEnumerationState(
    var state: ULong = 0uL,
    var itemsPtr: Long = 0L,
    var mutationsPtr: Long = 0L,
    val extra: ULongArray = ULongArray(5),
) {
    companion object {
        const val ENCODING: String = "{?=L^@^L[5L]}"
        const val ENCODING_REF: String = "^{?=L^@^L[5L]}"

        internal fun typeLayout(): TypeLayout<NSFastEnumerationState> =
            object : TypeLayout<NSFastEnumerationState> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 64L

                override fun readNative(addr: Long): NSFastEnumerationState =
                    NSFastEnumerationState(
                        PrimitiveLayouts.U64.readNative(addr),
                        PrimitiveLayouts.I64.readNative(addr + 8L),
                        PrimitiveLayouts.I64.readNative(addr + 16L),
                        PrimitiveArrayLayouts.uLongArray(5).readNative(addr + 24L),
                    )

                override fun writeNative(addr: Long, value: NSFastEnumerationState) {
                    PrimitiveLayouts.U64.writeNative(addr, value.state)
                    PrimitiveLayouts.I64.writeNative(addr + 8L, value.itemsPtr)
                    PrimitiveLayouts.I64.writeNative(addr + 16L, value.mutationsPtr)
                    PrimitiveArrayLayouts.uLongArray(5).writeNative(addr + 24L, value.extra)
                }

                override fun readBytes(buf: ByteArray, offset: Int): NSFastEnumerationState =
                    NSFastEnumerationState(
                        PrimitiveLayouts.U64.readBytes(buf, offset),
                        PrimitiveLayouts.I64.readBytes(buf, offset + 8),
                        PrimitiveLayouts.I64.readBytes(buf, offset + 16),
                        PrimitiveArrayLayouts.uLongArray(5).readBytes(buf, offset + 24),
                    )

                override fun writeBytes(buf: ByteArray, offset: Int, value: NSFastEnumerationState) {
                    PrimitiveLayouts.U64.writeBytes(buf, offset, value.state)
                    PrimitiveLayouts.I64.writeBytes(buf, offset + 8, value.itemsPtr)
                    PrimitiveLayouts.I64.writeBytes(buf, offset + 16, value.mutationsPtr)
                    PrimitiveArrayLayouts.uLongArray(5).writeBytes(buf, offset + 24, value.extra)
                }
            }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is NSFastEnumerationState) return false

        if (state != other.state) return false
        if (itemsPtr != other.itemsPtr) return false
        if (mutationsPtr != other.mutationsPtr) return false
        if (!extra.contentEquals(other.extra)) return false

        return true
    }

    override fun hashCode(): Int {
        var result = state.hashCode()
        result = 31 * result + itemsPtr.hashCode()
        result = 31 * result + mutationsPtr.hashCode()
        result = 31 * result + extra.contentHashCode()
        return result
    }
}
