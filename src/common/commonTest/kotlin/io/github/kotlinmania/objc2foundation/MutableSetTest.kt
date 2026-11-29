// port-lint: tests tests/mutable_set.rs
package io.github.kotlinmania.objc2foundation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class MutableSetTest {
    @Test
    fun testInsert() {
        val set = NSMutableSet.new<NSString>()
        assertTrue(set.is_empty())
        set.addObject(ns_string("one"))
        set.addObject(ns_string("one"))
        assertEquals(1uL, set.count())
        set.addObject(ns_string("two"))
        assertEquals(2uL, set.count())
    }

    @Test
    fun testInsertNumber() {
        val set = NSMutableSet.new<NSNumber>()
        set.addObject(NSNumber.new_u32(42u))
        set.addObject(NSNumber.new_u32(42u))
        assertEquals(1uL, set.count())
    }

    @Test
    fun testRemove() {
        val strs = listOf(ns_string("one"), ns_string("two"), ns_string("three"))
        val set = NSMutableSet.from_slice(strs)

        assertTrue(set.containsObject(ns_string("one")))
        set.removeObject(ns_string("one"))
        assertFalse(set.containsObject(ns_string("one")))
        assertEquals(2uL, set.count())

        set.removeObject(ns_string("one"))
        assertEquals(2uL, set.count())
    }

    @Test
    fun testClear() {
        val strs = listOf(ns_string("one"), ns_string("two"), ns_string("three"))
        val set = NSMutableSet.from_slice(strs)
        assertEquals(3, set.len())

        set.removeAllObjects()
        assertTrue(set.is_empty())
    }

    @Test
    fun testToVec() {
        val strs =
            listOf(
                NSMutableString.from_str("one"),
                NSMutableString.from_str("two"),
                NSMutableString.from_str("three"),
            )
        val set = NSMutableSet.from_retained_slice(strs)

        val vec = set.to_vec()
        for (str in vec) {
            str.appendString(ns_string(" times zero is zero"))
        }

        assertEquals(3, vec.size)
        assertTrue(vec.all { it.hasSuffix(ns_string("zero")) })
    }

    @Test
    fun testExtend() {
        val set = NSMutableSet.new<NSString>()
        assertTrue(set.is_empty())

        set.extend(listOf(ns_string("one"), ns_string("two"), ns_string("three")))
        assertEquals(3, set.len())
    }

    @Test
    fun testMutableCopy() {
        val set1 = NSSet.from_slice(listOf(ns_string("one"), ns_string("two"), ns_string("three")))
        val set2 = set1.mutableCopy()
        set2.addObject(ns_string("four"))

        assertTrue(set1.isSubsetOfSet(set2))
        assertNotEquals(set1.mutableCopy(), set2)
    }
}
