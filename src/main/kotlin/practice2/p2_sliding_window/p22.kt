fun p22(array: IntArray, k: Int): Int {
    var sum = array.copyOfRange(0, k).sum()
    var max = sum
    for (i in k..array.lastIndex) {
        sum += array[i] - array[i-k]
        max = maxOf(max, sum)
    }
    return max
}

fun main() {
    val arrays = listOf(intArrayOf(2,1,5,1,3,2))
    val Ks = listOf(3)
    for (i in arrays.indices) {
        println(p22(arrays[i], Ks[i]))
    }
}