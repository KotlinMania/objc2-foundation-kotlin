// port-lint: tests tests/uuid.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.objc2foundation.generated.NSUUID
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class UuidTest {
    @Test
    fun defaultIsRandom() {
        val uuid1 = NSUUID.new()
        val uuid2 = NSUUID.UUID()
        assertNotEquals(uuid1, uuid2, "Statistically very unlikely")
    }

    @Test
    fun testNew() {
        val uuid1 = NSUUID.UUID()
        val uuid2 = NSUUID.UUID()
        assertNotEquals(uuid1, uuid2, "Statistically very unlikely")
    }

    @Test
    fun testBytes() {
        val expectedBytes = UByteArray(16) { 10u.toUByte() }
        val uuid = NSUUID.fromBytes(expectedBytes)
        assertTrue(expectedBytes.contentEquals(uuid.asBytes()))
    }

    @Test
    fun displayDebug() {
        val uuid = NSUUID.fromBytes(UByteArray(16) { 10u.toUByte() })
        val expected = "0A0A0A0A-0A0A-0A0A-0A0A-0A0A0A0A0A0A"
        assertEquals(expected, uuid.toString())
        assertEquals(expected, uuid.UUIDString().toString())
    }

    @Test
    fun testNilAndFromString() {
        val nilUuid = NSUUID.nil()
        assertEquals("00000000-0000-0000-0000-000000000000", nilUuid.toString())

        val parsed = NSUUID.fromString(ns_string("0a0a0a0a-0a0a-0a0a-0a0a-0a0a0a0a0a0a"))
        assertNotNull(parsed)
        assertEquals("0A0A0A0A-0A0A-0A0A-0A0A-0A0A0A0A0A0A", parsed.toString())
        assertEquals(NSComparisonResult.Descending, parsed.compare(nilUuid))

        assertNull(NSUUID.fromString(ns_string("invalid-uuid")))
    }
}
