package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import java.util.Arrays;
import java.util.Random;

class Solution0384_Shuffle_an_Array {
    private int[] nums;
    private int[] original;
    private Random rand;

    public Solution0384_Shuffle_an_Array(int[] nums) {
        this.nums = nums;
        this.original = Arrays.copyOf(nums, nums.length);
        this.rand = new Random();
    }

    public int[] reset() {
        nums = Arrays.copyOf(original, original.length);
        return nums;
    }

    public int[] shuffle() {
        for (int i = 0; i < nums.length; ++i) {
            swap(i, i + rand.nextInt(nums.length - i));
        }
        return nums;
    }

    private void swap(int i, int j) {
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int[] reset(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0384_Shuffle_an_Array (unsupported types (int[] reset(...)))");
        System.out.println("  Status  : Ready (custom constructor/method required)");
    }
}

/**
 * Your Solution0384_Shuffle_an_Array object will be instantiated and called as such:
 * Solution0384_Shuffle_an_Array obj = new Solution0384_Shuffle_an_Array(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */