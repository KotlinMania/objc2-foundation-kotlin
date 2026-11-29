// port-lint: source url.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.objc2foundation.generated.NSURL
import io.github.kotlinmania.rustlang.alloc.ffi.cstr.CString
import io.github.kotlinmania.rustlang.core.ffi.cstr.CStr

const val PATH_MAX: Int = 1024

fun NSURL.Companion.fromPath(
    path: String,
    isDirectory: Boolean = false,
    baseURL: NSURL? = null,
): NSURL? {
    val bytes = path.encodeToByteArray().asUByteArray()
    if (bytes.isEmpty()) return null
    val cstr = CString.new(bytes.toList()).ok() ?: return null
    val decoded =
        CStr
            .fromBytesWithNul(cstr.asBytesWithNul())
            .ok()
            ?.toStr()
            ?.ok() ?: return null
    return fileURLWithPath(decoded, isDirectory, baseURL)
}

fun NSURL.Companion.from_path(
    path: String,
    isDirectory: Boolean = false,
    baseURL: NSURL? = null,
): NSURL? = fromPath(path, isDirectory, baseURL)

fun NSURL.Companion.fromFilePath(path: String): NSURL? = fromPath(path, false, null)

fun NSURL.Companion.from_file_path(path: String): NSURL? = fromFilePath(path)

fun NSURL.Companion.fromDirectoryPath(path: String): NSURL? = fromPath(path, true, null)

fun NSURL.Companion.from_directory_path(path: String): NSURL? = fromDirectoryPath(path)

fun NSURL.toFilePath(): String? {
    if (!isFileURL()) return null
    val rawPath = path()?.rawString ?: return null
    val rawBytes = rawPath.encodeToByteArray()
    if (rawBytes.size >= PATH_MAX) return null
    val nulTerminated = UByteArray(rawBytes.size + 1)
    for (i in rawBytes.indices) {
        nulTerminated[i] = rawBytes[i].toUByte()
    }
    val cstr = CStr.fromBytesUntilNul(nulTerminated.toList()).ok() ?: return null
    return cstr.toStr().ok()
}

fun NSURL.to_file_path(): String? = toFilePath()
