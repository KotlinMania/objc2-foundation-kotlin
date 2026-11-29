// port-lint: tests tests/copying.rs
package io.github.kotlinmania.objc2foundation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CopyingTest {
    @Test
    fun copy() {
        val obj = NSString.new()
        val protocolObject: NSCopying = obj
        val copied = protocolObject.copy()
        assertEquals(obj, copied)
    }

    @Test
    fun copyMutable() {
        val obj = NSString.new()
        val protocolObject: NSMutableCopying = obj
        val copied = protocolObject.mutableCopy()
        assertTrue(copied is NSMutableString)
        assertEquals(obj, copied)
    }
}
