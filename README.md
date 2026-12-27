[![Instagram](https://img.shields.io/badge/Instagram-lacopydepastel-E4405F?style=for-the-badge&logo=instagram&logoColor=white)](https://instagram.com/lacopydepastel)
[![YouTube](https://img.shields.io/badge/YouTube-%40rvorine-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://youtube.com/@rvorine)
[![Website](https://img.shields.io/badge/Website-lacopydepastel.web.app-C6F432?style=for-the-badge&logo=googlechrome&logoColor=black)](https://lacopydepastel.web.app)

# Move Zeros to End (LeetCode 283)

[Solve it on LeetCode: Move Zeroes](https://leetcode.com/problems/move-zeroes/)

## Problem

Given an integer array `nums`, move all `0`s to the end while keeping the **relative order** of the non-zero elements. Do it **in place**, without making a copy of the array.

Example:

```
Input:  [0,1,0,3,12]     Output: [1,3,12,0,0]
Input:  [0]              Output: [0]
Input:  [4,2,0,0,5]      Output: [4,2,5,0,0]
```

## Solution

**Two pointers: one reads every element, one marks where the next non-zero goes.**

1. Start a `write` pointer at index 0.
2. Move a `read` pointer across the array.
3. When `nums[read]` is not zero, swap it with `nums[write]` and advance `write`.
4. When the loop ends, the non-zero values are at the front in their original order and the zeros are at the back.

Everything between `write` and `read` is always zero, so each swap brings a non-zero forward without reordering the others.

**Time:** O(n), a single pass.
**Space:** O(1), the array is changed in place.

## Implementations

| Language | File |
|---|---|
| Python | [`python/move_zeros_to_end.py`](python/move_zeros_to_end.py) |
| Java | [`java/MoveZerosToEnd.java`](java/MoveZerosToEnd.java) |
| Kotlin | [`kotlin/MoveZerosToEnd.kt`](kotlin/MoveZerosToEnd.kt) |
| JavaScript | [`javascript/moveZerosToEnd.js`](javascript/moveZerosToEnd.js) |
| C# | [`csharp/MoveZerosToEnd.cs`](csharp/MoveZerosToEnd.cs) |

---

**Keywords:** move zeros to end, move zeroes, LeetCode 283, two pointers, in-place array, DSA, coding interview, Python, Java, Kotlin, JavaScript, C#
