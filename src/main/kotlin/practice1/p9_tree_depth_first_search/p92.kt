package practice1.p9_tree_depth_first_search

import TreeNode

fun main() {
    val arrays = arrayOf(
        arrayOf(intArrayOf(1), intArrayOf(2,3), intArrayOf(4,5,6,7)),
        arrayOf(intArrayOf(12), intArrayOf(7,1), intArrayOf(9,-1,10,5)),
        arrayOf(intArrayOf(12), intArrayOf(7,1), intArrayOf(9,-1,10,5)),
    )
    val sums = arrayOf(10, 23, 16)
    for (i in arrays.indices) {
        val root = TreeNode.build(arrays[i])
        val hasPath = p92(root, sums[i])
        println("Tree has path: $hasPath")
    }
}

private fun p92(node: TreeNode?, sum: Int): Boolean {
    if (node == null)
        return false
    if (node.value == sum && node.left == null && node.right == null) {
        return true
    }
    return p92(node.left, sum - node.value) || p92(node.right, sum - node.value)
}