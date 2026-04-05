package practice1.p9_tree_depth_first_search

import TreeNode

fun main() {
    val arrays = arrayOf(
        arrayOf(intArrayOf(1), intArrayOf(7,9), intArrayOf(4,5,2,7)),
        arrayOf(intArrayOf(12), intArrayOf(7,1), intArrayOf(4,-1,10,5)),
    )
    val sums = arrayOf(12, 23)
    for (i in arrays.indices) {
        val root = TreeNode.build(arrays[i])
        val paths = sample.p9_tree_depth_first_search.p93(root, sums[i])
        for (path in paths) {
            print("$path, ")
        }
        println()
    }
}

fun p93(root: TreeNode?, sum: Int): List<List<Int>> {

}