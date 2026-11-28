package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2442_Count_Number_of_Distinct_Integers_After_Reverse_Operations {
    public int countDistinctIntegers(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for (int x : nums) {
            s.add(x);
        }
        for (int x : nums) {
            int y = 0;
            while (x > 0) {
                y = y * 10 + x % 10;
                x /= 10;
            }
            s.add(y);
        }
        return s.size();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2442_Count_Number_of_Distinct_Integers_After_Reverse_Operations _tcSol = new Solution2442_Count_Number_of_Distinct_Integers_After_Reverse_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,13,10,12,31]");
        try {
            int[] nums = new int[]{1, 13, 10, 12, 31};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countDistinctIntegers(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,2,2]");
        try {
            int[] nums = new int[]{2, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countDistinctIntegers(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}