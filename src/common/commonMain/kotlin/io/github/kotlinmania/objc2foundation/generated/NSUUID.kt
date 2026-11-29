// port-lint: source generated/NSUUID.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.objc2foundation.generated

import io.github.kotlinmania.objc2foundation.NSCoder
import io.github.kotlinmania.objc2foundation.NSComparisonResult
import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSString
import kotlin.random.Random

/**
 * A universally unique value that can be used to identify types, interfaces, and other items.
 *
 * [Apple's documentation](https://developer.apple.com/documentation/foundation/nsuuid?language=objc)
 */
open class NSUUID :
    NSObject,
    NSCopying,
    NSSecureCoding {
    private val bytesStorage: UByteArray

    constructor() : super() {
        this.bytesStorage = generateRandomV4Bytes()
    }

    constructor(bytes: UByteArray) : super() {
        require(bytes.size == 16) { "NSUUID requires exactly 16 bytes, got ${bytes.size}" }
        this.bytesStorage = bytes.copyOf()
    }

    internal fun rawBytesCopy(): UByteArray = bytesStorage.copyOf()

    open fun UUIDString(): NSString = NSString(formatUuidBytes(bytesStorage))

    open fun compare(otherUuid: NSUUID): NSComparisonResult {
        for (i in 0 until 16) {
            val cmp = bytesStorage[i].compareTo(otherUuid.bytesStorage[i])
            if (cmp != 0) {
                return NSComparisonResult.from(cmp)
            }
        }
        return NSComparisonResult.Same
    }

    override fun copy(): NSUUID =
        if (this::class == NSUUID::class) this else NSUUID(bytesStorage)

    override fun encodeWithCoder(coder: NSCoder) {
        coder.hashCode()
    }

    override fun initWithCoder(coder: NSCoder): NSUUID {
        coder.hashCode()
        return this
    }

    override fun isEqual(other: Any?): Boolean {
        if (this === other) return true
        if (other !is NSUUID) return false
        return bytesStorage.contentEquals(other.bytesStorage)
    }

    override fun equals(other: Any?): Boolean = isEqual(other)

    override fun hashCode(): Int = bytesStorage.contentHashCode()

    override fun toString(): String = UUIDString().rawString

    companion object {
        private const val HEX_DIGITS = "0123456789ABCDEF"

        private fun generateRandomV4Bytes(): UByteArray {
            val raw =
                Random.Default
                    .nextBytes(16)
                    .asUByteArray()
                    .copyOf()
            raw[6] = ((raw[6].toInt() and 0x0F) or 0x40).toUByte()
            raw[8] = ((raw[8].toInt() and 0x3F) or 0x80).toUByte()
            return raw
        }

        private fun formatUuidBytes(bytes: UByteArray): String {
            val sb = StringBuilder(36)
            for (i in 0 until 16) {
                if (i == 4 || i == 6 || i == 8 || i == 10) {
                    sb.append('-')
                }
                val b = bytes[i].toInt() and 0xFF
                sb.append(HEX_DIGITS[b ushr 4])
                sb.append(HEX_DIGITS[b and 0x0F])
            }
            return sb.toString()
        }

        private fun hexVal(ch: Char): Int =
            when (ch) {
                in '0'..'9' -> ch - '0'
                in 'a'..'f' -> ch - 'a' + 10
                in 'A'..'F' -> ch - 'A' + 10
                else -> -1
            }

        private fun parseUuidString(str: String): UByteArray? {
            if (str.length != 36) return null
            if (str[8] != '-' || str[13] != '-' || str[18] != '-' || str[23] != '-') return null
            val out = UByteArray(16)
            var outIdx = 0
            var pos = 0
            while (pos < 36) {
                if (pos == 8 || pos == 13 || pos == 18 || pos == 23) {
                    pos++
                    continue
                }
                val hi = hexVal(str[pos])
                val lo = hexVal(str[pos + 1])
                if (hi < 0 || lo < 0) return null
                out[outIdx++] = ((hi shl 4) or lo).toUByte()
                pos += 2
            }
            return if (outIdx == 16) out else null
        }

        fun UUID(): NSUUID = NSUUID()

        fun new(): NSUUID = NSUUID()

        fun init(): NSUUID = NSUUID()

        fun initWithUUIDString(string: NSString): NSUUID? {
            val parsed = parseUuidString(string.rawString) ?: return null
            return NSUUID(parsed)
        }
    }
}
