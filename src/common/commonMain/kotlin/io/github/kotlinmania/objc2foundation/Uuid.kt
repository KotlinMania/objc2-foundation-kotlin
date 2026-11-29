// port-lint: source uuid.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.objc2foundation.generated.NSUUID

internal class UuidBytes(
    val value: UByteArray,
) {
    companion object {
        const val ENCODING_REF: String = "^[16C]"
    }
}

/**
 * The nil UUID (all zeros).
 */
fun NSUUID.Companion.nil(): NSUUID = fromBytes(UByteArray(16))

/**
 * Create a new [NSUUID] from the given 16 bytes.
 */
fun NSUUID.Companion.fromBytes(bytes: UByteArray): NSUUID = NSUUID(UuidBytes(bytes).value)

/**
 * Parse a new [NSUUID] from the canonical 36-character string representation.
 */
fun NSUUID.Companion.fromString(string: NSString): NSUUID? = initWithUUIDString(string)

/**
 * Convert the UUID to a 16-byte array.
 */
fun NSUUID.asBytes(): UByteArray = rawBytesCopy()

internal fun NSUUID.fmt(f: StringBuilder) {
    f.append(UUIDString().rawString)
}
