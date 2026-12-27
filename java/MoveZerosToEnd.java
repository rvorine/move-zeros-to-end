import java.util.Arrays;

public class MoveZerosToEnd {

    static int[] moveZeroes(int[] nums) {
        int write = 0; // where the next non-zero value goes
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != 0) {
                int temp = nums[write];
                nums[write] = nums[read];
                nums[read] = temp;
                write++;
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(moveZeroes(new int[]{0, 1, 0, 3, 12})));  // [1, 3, 12, 0, 0]
        System.out.println(Arrays.toString(moveZeroes(new int[]{0})));               // [0]
        System.out.println(Arrays.toString(moveZeroes(new int[]{4, 2, 0, 0, 5})));   // [4, 2, 5, 0, 0]
    }
}
