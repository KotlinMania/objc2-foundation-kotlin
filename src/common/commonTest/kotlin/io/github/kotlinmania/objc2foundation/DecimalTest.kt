// port-lint: tests tests/decimal_number.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.objc2foundation.generated.NSCalculationError
import io.github.kotlinmania.objc2foundation.generated.NSRoundingMode
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class DecimalTest {
    @Test
    fun testDecimalLayoutRoundtrip() {
        val mantissa = ushortArrayOf(12u, 34u, 56u, 0u, 0u, 0u, 0u, 0u)
        val dec = NSDecimal(inner = 0x01020304, mantissa = mantissa)
        val layout = NSDecimal.typeLayout()
        assertEquals(20L, layout.sizeBytes)
        assertEquals(4L, layout.alignBytes)

        val buf = ByteArray(20)
        layout.writeBytes(buf, 0, dec)
        val decoded = layout.readBytes(buf, 0)
        assertEquals(dec, decoded)
        assertEquals(dec.hashCode(), decoded.hashCode())
    }

    @Test
    fun testRoundingModesAndCalculationErrors() {
        assertEquals(0uL, NSRoundingMode.RoundPlain.rawValue)
        assertEquals(3uL, NSRoundingMode.RoundBankers.rawValue)
        assertNotEquals(NSRoundingMode.RoundDown, NSRoundingMode.RoundUp)

        assertEquals(0uL, NSCalculationError.NoError.rawValue)
        assertEquals(4uL, NSCalculationError.DivideByZero.rawValue)
    }
}
