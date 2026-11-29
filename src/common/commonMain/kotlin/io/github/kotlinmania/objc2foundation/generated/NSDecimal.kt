// port-lint: source generated/NSDecimal.rs
package io.github.kotlinmania.objc2foundation.generated

import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * Policies for rounding off decimal numbers.
 *
 * [Apple's documentation](https://developer.apple.com/documentation/foundation/nsroundingmode?language=objc)
 */
data class NSRoundingMode(
    val rawValue: NSUInteger,
) {
    companion object {
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"

        val RoundPlain: NSRoundingMode = NSRoundingMode(0uL)
        val RoundDown: NSRoundingMode = NSRoundingMode(1uL)
        val RoundUp: NSRoundingMode = NSRoundingMode(2uL)
        val RoundBankers: NSRoundingMode = NSRoundingMode(3uL)
    }
}

/**
 * Calculation error constants used to describe an error in decimal arithmetic.
 *
 * [Apple's documentation](https://developer.apple.com/documentation/foundation/nscalculationerror?language=objc)
 */
data class NSCalculationError(
    val rawValue: NSUInteger,
) {
    companion object {
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"

        val NoError: NSCalculationError = NSCalculationError(0uL)
        val LossOfPrecision: NSCalculationError = NSCalculationError(1uL)
        val Underflow: NSCalculationError = NSCalculationError(2uL)
        val Overflow: NSCalculationError = NSCalculationError(3uL)
        val DivideByZero: NSCalculationError = NSCalculationError(4uL)
    }
}
