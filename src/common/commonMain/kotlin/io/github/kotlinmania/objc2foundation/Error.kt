// port-lint: source error.rs
package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.objc2foundation.generated.NSErrorDomain
import io.github.kotlinmania.objc2foundation.generated.NSErrorUserInfoKey
import io.github.kotlinmania.objc2foundation.generated.NSHelpAnchorErrorKey
import io.github.kotlinmania.objc2foundation.generated.NSLocalizedDescriptionKey
import io.github.kotlinmania.objc2foundation.generated.NSLocalizedFailureReasonErrorKey
import io.github.kotlinmania.objc2foundation.generated.NSLocalizedRecoveryOptionsErrorKey
import io.github.kotlinmania.objc2foundation.generated.NSLocalizedRecoverySuggestionErrorKey
import io.github.kotlinmania.objc2foundation.generated.NSRecoveryAttempterErrorKey
import io.github.kotlinmania.objc2foundation.generated.NSSecureCoding
import io.github.kotlinmania.objc2foundation.generated.NSUnderlyingErrorKey
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct

/**
 * Information about an error condition including a domain, a domain-specific error code,
 * and application-specific information.
 */
open class NSError(
    domain: NSErrorDomain = NSString(""),
    code: NSInteger = 0L,
    userInfo: NSDictionary<*, *>? = null,
) : NSObject(),
    NSCopying,
    NSSecureCoding {
    private val fixedDomain: NSErrorDomain = domain
    private val fixedCode: NSInteger = code
    private val fixedUserInfo: Map<NSErrorUserInfoKey, Any>? = extractUserInfo(userInfo)

    companion object {
        private fun extractUserInfo(dict: NSDictionary<*, *>?): Map<NSErrorUserInfoKey, Any>? {
            if (dict == null) return null
            val keys = dict.allKeys().to_vec()
            val values = dict.allValues().to_vec()
            val out = LinkedHashMap<NSErrorUserInfoKey, Any>(keys.size)
            for (i in keys.indices) {
                val rawKey = keys[i]
                val key = if (rawKey is NSString) rawKey else NSString(rawKey.toString())
                out[key] = values[i]
            }
            return out
        }

        /**
         * Construct a new [NSError] with the given code in the given domain.
         */
        fun new(
            code: NSInteger,
            domain: NSErrorDomain,
        ): NSError = NSError(domain, code, null)

        /**
         * Accessor for [NSLocalizedDescriptionKey].
         */
        fun NSLocalizedDescriptionKey(): NSErrorUserInfoKey =
            io.github.kotlinmania.objc2foundation.generated.NSLocalizedDescriptionKey

        fun errorWithDomain_code_userInfo(
            domain: NSErrorDomain,
            code: NSInteger,
            dict: NSDictionary<*, *>? = null,
        ): NSError = NSError(domain, code, dict)

        fun initWithDomain_code_userInfo(
            domain: NSErrorDomain,
            code: NSInteger,
            dict: NSDictionary<*, *>? = null,
        ): NSError = NSError(domain, code, dict)

        fun init(): NSError = NSError()

        fun setUserInfoValueProviderForDomain_provider(
            errorDomain: NSErrorDomain,
            provider: Any? = null,
        ) {
            errorDomain.length()
            provider?.hashCode()
        }

        fun userInfoValueProviderForDomain(
            errorDomain: NSErrorDomain,
        ): Any? {
            errorDomain.length()
            return null
        }
    }

    fun domain(): NSErrorDomain = fixedDomain

    fun code(): NSInteger = fixedCode

    fun userInfo(): NSDictionary<NSErrorUserInfoKey, Any> =
        if (fixedUserInfo != null) NSDictionary(fixedUserInfo) else NSDictionary()

    fun localizedDescription(): NSString {
        val desc = fixedUserInfo?.get(NSLocalizedDescriptionKey)
        if (desc != null) {
            return if (desc is NSString) desc else NSString(desc.toString())
        }
        return NSString("${fixedDomain.rawString} $fixedCode")
    }

    fun localizedFailureReason(): NSString? =
        fixedUserInfo?.get(NSLocalizedFailureReasonErrorKey) as? NSString

    fun localizedRecoverySuggestion(): NSString? =
        fixedUserInfo?.get(NSLocalizedRecoverySuggestionErrorKey) as? NSString

    fun localizedRecoveryOptions(): NSArray<NSString>? {
        val raw = fixedUserInfo?.get(NSLocalizedRecoveryOptionsErrorKey) as? NSArray<*> ?: return null
        return NSArray(raw.to_vec().filterIsInstance<NSString>())
    }

    fun recoveryAttempter(): Any? =
        fixedUserInfo?.get(NSRecoveryAttempterErrorKey)

    fun helpAnchor(): NSString? =
        fixedUserInfo?.get(NSHelpAnchorErrorKey) as? NSString

    fun underlyingErrors(): NSArray<NSError> {
        val raw = fixedUserInfo?.get(NSUnderlyingErrorKey) as? NSArray<*> ?: return NSArray()
        return NSArray(raw.to_vec().filterIsInstance<NSError>())
    }

    fun fmt(): String = toString()

    fun fmt(formatter: Any?): String {
        if (formatter is StringBuilder) {
            val debug = DebugStruct(formatter, "NSError")
            debug.field("code", code())
            debug.field("localizedDescription", localizedDescription())
            debug.field("domain", domain())
            debug.field("userInfo", userInfo())
            debug.finishNonExhaustive()
            return formatter.toString()
        }
        val sb = StringBuilder()
        val debug = DebugStruct(sb, "NSError")
        debug.field("code", code())
        debug.field("localizedDescription", localizedDescription())
        debug.field("domain", domain())
        debug.field("userInfo", userInfo())
        debug.finishNonExhaustive()
        return sb.toString()
    }

    override fun toString(): String = localizedDescription().rawString

    override fun copy(): NSError =
        NSError(
            fixedDomain,
            fixedCode,
            fixedUserInfo?.let { NSDictionary(it) },
        )

    override fun encodeWithCoder(coder: NSCoder) {
        coder.hashCode()
    }

    override fun initWithCoder(coder: NSCoder): Any {
        coder.hashCode()
        return this
    }

    override fun isEqual(other: Any?): Boolean {
        if (this === other) return true
        if (other !is NSError) return false
        return fixedCode == other.fixedCode && fixedDomain == other.fixedDomain && fixedUserInfo == other.fixedUserInfo
    }

    override fun equals(other: Any?): Boolean = isEqual(other)

    override fun hashCode(): Int {
        var result = fixedCode.hashCode()
        result = 31 * result + fixedDomain.hashCode()
        result = 31 * result + (fixedUserInfo?.hashCode() ?: 0)
        return result
    }
}
