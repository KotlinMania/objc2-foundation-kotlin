#if canImport(Testing)
import Objc2Foundation
import Testing

@Suite("Objc2Foundation Swift Export Tests")
struct Objc2FoundationExportTests {
    @Test("NSString and NSMutableString operations")
    func testStrings() {
        let hello = ns_string(value: "Hello, Swift")
        let same = NSString.Companion.shared.from_str(string: "Hello, Swift")
        #expect(hello == same)
        #expect(hello.length() == 12)
        #expect(hello.len() == 12)
        #expect(hello.rawString == "Hello, Swift")
        #expect(hello.to_str() == "Hello, Swift")
        #expect(hello.hasPrefix(prefix: ns_string(value: "Hello")))
        #expect(hello.hasSuffix(suffix: ns_string(value: "Swift")))

        let joined = hello.stringByAppendingPathComponent(str: ns_string(value: "README.md"))
        #expect(joined.toString() == "Hello, Swift/README.md")

        let mutable = NSMutableString.Companion.shared.from_str(string: "foo")
        mutable.appendString(other: ns_string(value: "bar"))
        mutable.write_str(s: "-baz")
        #expect(mutable.toString() == "foobar-baz")
        #expect(mutable.length() == 10)
    }

    @Test("NSRange and CoreGraphics geometry")
    func testRangeAndGeometry() {
        let range = NSRange.Companion.shared.new(location: UInt64(3), length: UInt64(5))
        #expect(range.location == 3)
        #expect(range.length == 5)
        #expect(range.end() == 8)
        #expect(range.contains(index: UInt64(5)))
        #expect(!range.contains(index: UInt64(8)))
        #expect(!range.isEmpty())

        let empty = NSRange.Companion.shared.new(location: UInt64(4), length: UInt64(0))
        #expect(empty.isEmpty())

        let point = NSMakePoint(x: 3.5, y: 7.25)
        let size = NSMakeSize(w: 100.0, h: 50.0)
        let rect = NSMakeRect(x: 3.5, y: 7.25, w: 100.0, h: 50.0)
        #expect(NSEqualPoints(a: rect.origin, b: point))
        #expect(NSEqualSizes(a: rect.size, b: size))
        #expect(NSEqualRects(a: rect, b: CGRect(origin: point, size: size)))
        #expect(NSRectEdge.Companion.shared.MaxX.rawValue == 2)
    }

    @Test("NSNumber conversions and NSComparisonResult ordering")
    func testNumbersAndComparison() {
        let n42 = NSNumber.Companion.shared.new_i32(val_: 42)
        let n100 = NSNumber.Companion.shared.new_u64(val_: 100)
        let nFloat = NSNumber.Companion.shared.new_f64(val_: 3.25)
        let nTrue = NSNumber.Companion.shared.new_bool(val_: true)

        #expect(n42.as_i32() == 42)
        #expect(n42.as_i64() == 42)
        #expect(n100.as_u64() == 100)
        #expect(nFloat.as_f64() == 3.25)
        #expect(nTrue.as_bool())

        #expect(n42 < n100)
        #expect(n42.compare(other: n100) == .Ascending)
        #expect(n100.compare(other: n42) == .Descending)
        #expect(n42.compare(other: NSNumber.Companion.shared.new_i64(val_: 42)) == .Same)
    }

    @Test("NSError, NSArray, NSDictionary, NSMutableSet, and NSDecimal")
    func testCollectionsErrorAndDecimal() {
        let err = NSError.Companion.shared.new(code: -42, domain: generated.NSCocoaErrorDomain)
        #expect(err.code() == -42)
        #expect(err.domain().toString() == "NSCocoaErrorDomain")
        #expect(err.toString() == "NSCocoaErrorDomain -42")

        let arr = NSArray.Companion.shared.from_slice(
            slice: [ns_string(value: "alpha"), ns_string(value: "beta"), ns_string(value: "gamma")]
        )
        #expect(arr.len() == 3)
        #expect(arr.count() == 3)
        #expect(arr.containsObject(anObject: ns_string(value: "beta")))

        let sub = arr.subarrayWithRange(
            range: NSRange.Companion.shared.new(location: UInt64(1), length: UInt64(2))
        )
        #expect(sub.len() == 2)

        let dict = NSDictionary.Companion.shared.from_slices(
            keys: [ns_string(value: "k1"), ns_string(value: "k2")],
            objects: [ns_string(value: "v1"), ns_string(value: "v2")]
        )
        #expect(dict.len() == 2)
        let lookedUp = dict.objectForKey(aKey: ns_string(value: "k2")) as? NSString
        #expect(lookedUp?.toString() == "v2")

        let mset = NSMutableSet.Companion.shared.new()
        mset.addObject(anObject: ns_string(value: "item"))
        mset.addObject(anObject: ns_string(value: "item"))
        mset.addObject(anObject: ns_string(value: "other"))
        #expect(mset.count() == 2)
        #expect(mset.containsObject(anObject: ns_string(value: "item")))

        #expect(NSDecimal.Companion.shared.ENCODING == "{?=b8b4b1b1b18[8S]}")
        #expect(NSDecimal.Companion.shared.ENCODING_REF == "^{?=b8b4b1b1b18[8S]}")
    }

    @Test("NSURL file paths and NSUUID parsing")
    func testUrlAndUuid() {
        let fileUrl = from_file_path(
            generated.NSURL.Companion.shared,
            path: "/Users/test/project/README.md"
        )
        #expect(fileUrl != nil)
        #expect(fileUrl?.isFileURL() == true)
        if let unwrappedUrl = fileUrl {
            #expect(to_file_path(unwrappedUrl) == "/Users/test/project/README.md")
        }
        #expect(from_file_path(generated.NSURL.Companion.shared, path: "") == nil)
        #expect(from_file_path(generated.NSURL.Companion.shared, path: "/bad\0path") == nil)

        let nilUuid = Objc2Foundation.nil(generated.NSUUID.Companion.shared)
        #expect(nilUuid.UUIDString().toString() == "00000000-0000-0000-0000-000000000000")

        let parsed = fromString(
            generated.NSUUID.Companion.shared,
            string: ns_string(value: "a1a2a3a4-b1b2-c1c2-d1d2-d3d4d5d6d7d8")
        )
        #expect(parsed != nil)
        #expect(parsed?.UUIDString().toString() == "A1A2A3A4-B1B2-C1C2-D1D2-D3D4D5D6D7D8")
        if let unwrappedUuid = parsed {
            #expect(nilUuid.compare(otherUuid: unwrappedUuid) == .Ascending)
        }
        #expect(
            fromString(generated.NSUUID.Companion.shared, string: ns_string(value: "not-a-uuid"))
                == nil
        )

        let random1 = generated.NSUUID.Companion.shared.UUID()
        let random2 = generated.NSUUID.Companion.shared.UUID()
        #expect(random1 != random2)
    }
}
#elseif canImport(XCTest)
import Objc2Foundation
import XCTest

final class Objc2FoundationExportTests: XCTestCase {
    func testStringsAndUuid() {
        let hello = ns_string(value: "Hello, Swift")
        XCTAssertEqual(hello.length(), 12)
        let nilUuid = Objc2Foundation.nil(generated.NSUUID.Companion.shared)
        XCTAssertEqual(nilUuid.UUIDString().toString(), "00000000-0000-0000-0000-000000000000")
    }
}
#endif
