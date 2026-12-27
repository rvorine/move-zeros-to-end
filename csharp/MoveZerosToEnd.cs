using System;

class MoveZerosToEnd
{
    static int[] MoveZeroes(int[] nums)
    {
        int write = 0; // where the next non-zero value goes
        for (int read = 0; read < nums.Length; read++)
        {
            if (nums[read] != 0)
            {
                (nums[write], nums[read]) = (nums[read], nums[write]);
                write++;
            }
        }
        return nums;
    }

    static void Main()
    {
        Console.WriteLine(string.Join(", ", MoveZeroes(new int[] { 0, 1, 0, 3, 12 })));  // 1, 3, 12, 0, 0
        Console.WriteLine(string.Join(", ", MoveZeroes(new int[] { 0 })));               // 0
        Console.WriteLine(string.Join(", ", MoveZeroes(new int[] { 4, 2, 0, 0, 5 })));   // 4, 2, 5, 0, 0
    }
}
