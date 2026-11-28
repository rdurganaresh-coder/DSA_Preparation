package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2568_Minimum_Impossible_OR {
    public int minImpossibleOR(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for (int x : nums) {
            s.add(x);
        }
        for (int i = 0;; ++i) {
            if (!s.contains(1 << i)) {
                return 1 << i;
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2568_Minimum_Impossible_OR _tcSol = new Solution2568_Minimum_Impossible_OR();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,1]");
        try {
            int[] nums = new int[]{2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minImpossibleOR(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,3,2]");
        try {
            int[] nums = new int[]{5, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minImpossibleOR(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}