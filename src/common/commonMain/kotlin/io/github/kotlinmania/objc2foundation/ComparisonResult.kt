// port-lint: source comparison_result.rs
package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.rustlang.core.cmp.Ordering

/**
 * Constants that indicate sort order.
 */
enum class NSComparisonResult(
    val value: NSInteger,
) {
    Ascending(-1L),
    Same(0L),
    Descending(1L),
    ;

    companion object {
        const val ENCODING: String = "q"
        const val ENCODING_REF: String = "^q"

        fun default(): NSComparisonResult = Same

        internal fun fromOrdering(order: Ordering): NSComparisonResult =
            when (order) {
                Ordering.Less -> Ascending
                Ordering.Equal -> Same
                Ordering.Greater -> Descending
            }

        fun from(ordering: Int): NSComparisonResult =
            when {
                ordering < 0 -> fromOrdering(Ordering.Less)
                ordering > 0 -> fromOrdering(Ordering.Greater)
                else -> fromOrdering(Ordering.Equal)
            }

        fun from(comparisonResult: NSComparisonResult): Int =
            when (comparisonResult.toOrdering()) {
                Ordering.Less -> -1
                Ordering.Equal -> 0
                Ordering.Greater -> 1
            }
    }

    internal fun toOrdering(): Ordering =
        when (this) {
            Ascending -> Ordering.Less
            Same -> Ordering.Equal
            Descending -> Ordering.Greater
        }

    fun toInt(): Int = value.toInt()
}
