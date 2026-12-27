fun moveZeroes(nums: IntArray): IntArray {
    var write = 0 // where the next non-zero value goes
    for (read in nums.indices) {
        if (nums[read] != 0) {
            val temp = nums[write]
            nums[write] = nums[read]
            nums[read] = temp
            write++
        }
    }
    return nums
}

fun main() {
    println(moveZeroes(intArrayOf(0, 1, 0, 3, 12)).contentToString())  // [1, 3, 12, 0, 0]
    println(moveZeroes(intArrayOf(0)).contentToString())               // [0]
    println(moveZeroes(intArrayOf(4, 2, 0, 0, 5)).contentToString())   // [4, 2, 5, 0, 0]
}
