package aoc.util

import kotlin.random.Random

/**
 * An implementation of quick select
 *
 * Related to quicksort and also invented by Tony Hoare
 *
 * How Quicksort vs. Quickselect Differ
 *
 * Quicksort picks a pivot, partitions the list so smaller items go left and larger items go right, and then recursively sorts both sides ($O(n \log n)$).
 *
 * Quickselect does the exact same partition, checks which side target index n falls on, and discards the other side completely ($O(n)$ average).
 * Because you don't care about the exact order of the other items, you never touch that half again.
 *
 * Partially reorders this mutable list in-place using the Quickselect algorithm so that
 * the element at index [n] is the element that would appear at that position if the list
 * were fully sorted according to [comparator].
 *
 * All elements before index [n] (`0 until n`) are guaranteed to be less than or equal to
 * the element at [n], and all elements after index [n] (`(n + 1)..lastIndex`) are greater
 * than or equal to it. The relative order of elements within either partition is unspecified.
 *
 * Runs in $O(size)$ average time and $O(1)$ auxiliary space.
 *
 * @param n the zero-based target index to partition around (`0 <= n < size`).
 * @param comparator the [Comparator] used to compare elements of the list.
 * @throws IndexOutOfBoundsException if [n] is negative or greater than or equal to [size].
 */
fun <T> MutableList<T>.selectNthWith(n: Int, comparator: Comparator<T>) {
    if (n !in indices) {
        throw IndexOutOfBoundsException("Index $n out of bounds for length $size")
    }
    var left = 0
    var right = lastIndex

    while (left < right) {
        val pivotIndex = Random.nextInt(left, right + 1)
        val pivot = this[pivotIndex]
        this[pivotIndex] = this[right].also { this[right] = this[pivotIndex] }

        var storeIndex = left
        for (i in left until right) {
            if (comparator.compare(this[i], pivot) < 0) {
                this[storeIndex] = this[i].also { this[i] = this[storeIndex] }
                storeIndex++
            }
        }
        this[right] = this[storeIndex].also { this[storeIndex] = this[right] }

        when {
            n == storeIndex -> return
            n < storeIndex -> right = storeIndex - 1
            else -> left = storeIndex + 1
        }
    }
}
