package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1785_Minimum_Elements_to_Add_to_Form_a_Given_Sum {
    public int minElements(int[] nums, int limit, int goal) {
        // long s = Arrays.stream(nums).asLongStream().sum();
        long s = 0;
        for (int v : nums) {
            s += v;
        }
        long d = Math.abs(s - goal);
        return (int) ((d + limit - 1) / limit);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1785_Minimum_Elements_to_Add_to_Form_a_Given_Sum _tcSol = new Solution1785_Minimum_Elements_to_Add_to_Form_a_Given_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,-1,1], limit = 3, goal = -4");
        try {
            int[] nums = new int[]{1, -1, 1};
            int limit = 3;
            int goal = -4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minElements(nums, limit, goal)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,-10,9,1], limit = 100, goal = 0");
        try {
            int[] nums = new int[]{1, -10, 9, 1};
            int limit = 100;
            int goal = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minElements(nums, limit, goal)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}