// port-lint: source range.rs
package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.rustlang.core.num.checkedAdd
import io.github.kotlinmania.rustlang.core.num.checkedSub

/**
 * A structure representing a range of items.
 */
data class NSRange(
    val location: NSUInteger = 0uL,
    val length: NSUInteger = 0uL,
) : Comparable<NSRange> {
    companion object {
        const val ENCODING: String = "{_NSRange=QQ}"
        const val ENCODING_REF: String = "^{_NSRange=QQ}"

        fun new(location: NSUInteger, length: NSUInteger): NSRange =
            NSRange(location, length)

        fun new(location: Long, length: Long): NSRange =
            NSRange(location.toULong(), length.toULong())

        fun new(location: Int, length: Int): NSRange =
            NSRange(location.toULong(), length.toULong())

        fun from(start: Long, endExclusive: Long): NSRange {
            val diff = endExclusive.checkedSub(start)
            require(diff != null && diff >= 0L) { "Range end < start" }
            return NSRange(start.toULong(), diff.toULong())
        }

        fun from(range: LongRange): NSRange {
            require(range.last >= range.first - 1) { "Range end < start" }
            val length = if (range.isEmpty()) 0uL else (range.last - range.first + 1).toULong()
            return NSRange(range.first.toULong(), length)
        }

        fun from(range: IntRange): NSRange {
            require(range.last >= range.first - 1) { "Range end < start" }
            val length = if (range.isEmpty()) 0uL else (range.last - range.first + 1).toULong()
            return NSRange(range.first.toULong(), length)
        }

        fun from(nsrange: NSRange): LongRange = nsrange.toLongRange()
    }

    fun isEmpty(): Boolean = length == 0uL

    fun contains(index: NSUInteger): Boolean {
        val diff = index.checkedSub(location) ?: return false
        return diff < length
    }

    fun contains(index: Long): Boolean = if (index < 0L) false else contains(index.toULong())

    fun contains(index: Int): Boolean = if (index < 0) false else contains(index.toULong())

    fun end(): NSUInteger = location.checkedAdd(length) ?: error("NSRange too large")

    fun toLongRange(): LongRange {
        val endVal = end().toLong()
        return location.toLong() until endVal
    }

    override fun compareTo(other: NSRange): Int {
        val locCmp = location.compareTo(other.location)
        if (locCmp != 0) return locCmp
        return length.compareTo(other.length)
    }
}
