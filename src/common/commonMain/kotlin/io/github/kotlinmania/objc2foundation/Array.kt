// port-lint: source array.rs
package io.github.kotlinmania.objc2foundation

import io.github.kotlinmania.rustlang.core.cmp.Ordering
import io.github.kotlinmania.rustlang.core.fmt.DebugList

/**
 * An immutable, ordered collection of objects.
 */
open class NSArray<T : Any> :
    NSObject,
    NSCopying,
    NSMutableCopying,
    Iterable<T> {
    private val fixedList: List<T>

    protected open val list: List<T>
        get() = fixedList

    constructor() : super() {
        this.fixedList = emptyList()
    }

    constructor(elements: List<T>) : super() {
        this.fixedList = elements.toList()
    }

    companion object {
        fun <T : Any> new(): NSArray<T> = NSArray()

        fun <T : Any> from_slice(slice: List<T>): NSArray<T> = NSArray(slice)

        fun <T : Any> fromSlice(slice: List<T>): NSArray<T> = from_slice(slice)

        fun <T : Any> from_retained_slice(slice: List<T>): NSArray<T> = NSArray(slice)

        fun <T : Any> fromRetainedSlice(slice: List<T>): NSArray<T> = from_retained_slice(slice)

        fun <T : Any> arrayWithObjects(vararg objects: T): NSArray<T> =
            NSArray(objects.toList())
    }

    open fun count(): NSUInteger = list.size.toULong()

    open fun len(): Int = list.size

    open fun is_empty(): Boolean = list.isEmpty()

    open fun isEmpty(): Boolean = list.isEmpty()

    open fun objectAtIndex(index: NSUInteger): T = list[index.toInt()]

    open fun objectAtIndex(index: Int): T = list[index]

    open fun firstObject(): T? = list.firstOrNull()

    open fun lastObject(): T? = list.lastOrNull()

    open fun to_vec(): List<T> = list.toList()

    open fun toVec(): List<T> = to_vec()

    open fun containsObject(anObject: T): Boolean = list.contains(anObject)

    open fun indexOfObject(anObject: T): NSUInteger {
        val idx = list.indexOf(anObject)
        return if (idx >= 0) idx.toULong() else NSNotFound.toULong()
    }

    open fun subarrayWithRange(range: NSRange): NSArray<T> {
        val start = range.location.toInt()
        val end = range.end().toInt()
        return NSArray(list.subList(start, end))
    }

    override fun iterator(): Iterator<T> = list.iterator()

    override fun copy(): NSArray<T> =
        if (this::class == NSArray::class) this else NSArray(list)

    override fun mutableCopy(): NSMutableArray<T> = NSMutableArray(list)

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is NSArray<*>) return false
        return list == other.list
    }

    override fun hashCode(): Int = list.hashCode()

    internal fun fmt(f: StringBuilder) {
        DebugList(f).entries(list).finish()
    }

    override fun toString(): String {
        val sb = StringBuilder()
        fmt(sb)
        return sb.toString()
    }
}

/**
 * A mutable, ordered collection of objects.
 */
open class NSMutableArray<T : Any> : NSArray<T> {
    private val mutableList: MutableList<T>
    private var modCount = 0L

    override val list: List<T>
        get() = mutableList

    override fun iterator(): Iterator<T> =
        object : Iterator<T> {
            private val expectedModCount = modCount
            private var index = 0

            override fun hasNext(): Boolean {
                checkModCount()
                return index < mutableList.size
            }

            override fun next(): T {
                checkModCount()
                if (index >= mutableList.size) throw NoSuchElementException()
                return mutableList[index++]
            }

            private fun checkModCount() {
                if (expectedModCount != modCount) {
                    throw ConcurrentModificationException("mutation detected during enumeration")
                }
            }
        }

    constructor() : super() {
        this.mutableList = mutableListOf()
    }

    constructor(elements: List<T>) : super() {
        this.mutableList = elements.toMutableList()
    }

    constructor(initialCapacity: Int) : super() {
        this.mutableList = ArrayList(initialCapacity)
    }

    companion object {
        fun <T : Any> new(): NSMutableArray<T> = NSMutableArray()

        fun <T : Any> arrayWithCapacity(capacity: Int): NSMutableArray<T> =
            NSMutableArray(capacity)

        fun <T : Any> arrayWithCapacity(capacity: NSUInteger): NSMutableArray<T> =
            arrayWithCapacity(capacity.toInt())

        fun <T : Any> from_slice(slice: List<T>): NSMutableArray<T> =
            NSMutableArray(slice)

        fun <T : Any> fromSlice(slice: List<T>): NSMutableArray<T> = from_slice(slice)

        fun <T : Any> from_retained_slice(slice: List<T>): NSMutableArray<T> =
            NSMutableArray(slice)

        fun <T : Any> fromRetainedSlice(slice: List<T>): NSMutableArray<T> =
            from_retained_slice(slice)
    }

    fun addObject(anObject: T) {
        mutableList.add(anObject)
        modCount++
    }

    fun extend(elements: Iterable<T>) {
        for (item in elements) {
            addObject(item)
        }
    }

    fun insert(index: Int, anObject: T) {
        if (index < 0 || index > mutableList.size) {
            error("insertion index (is $index) should be <= len (is ${mutableList.size})")
        }
        insertObjectAtIndex(anObject, index.toULong())
    }

    internal fun sortByOrdering(compare: (T, T) -> Ordering) {
        mutableList.sortWith { a, b -> NSComparisonResult.fromOrdering(compare(a, b)).toInt() }
        modCount++
    }

    fun insertObjectAtIndex(anObject: T, index: NSUInteger) {
        mutableList.add(index.toInt(), anObject)
        modCount++
    }

    fun removeLastObject(): T? {
        if (mutableList.isEmpty()) return null
        modCount++
        return mutableList.removeAt(mutableList.size - 1)
    }

    fun removeObjectAtIndex(index: NSUInteger): T {
        modCount++
        return mutableList.removeAt(index.toInt())
    }

    fun removeObject(anObject: T): Boolean {
        val removed = mutableList.remove(anObject)
        if (removed) modCount++
        return removed
    }

    fun replaceObjectAtIndexWithObject(index: NSUInteger, anObject: T): T {
        modCount++
        return mutableList.set(index.toInt(), anObject)
    }

    fun removeAllObjects() {
        mutableList.clear()
        modCount++
    }

    override fun copy(): NSArray<T> = NSArray(mutableList)

    override fun mutableCopy(): NSMutableArray<T> = NSMutableArray(mutableList)
}
