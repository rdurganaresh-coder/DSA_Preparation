package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2780_Minimum_Index_of_a_Valid_Split {
    public int minimumIndex(List<Integer> nums) {
        int x = 0, cnt = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        for (int v : nums) {
            int t = freq.merge(v, 1, Integer::sum);
            if (cnt < t) {
                cnt = t;
                x = v;
            }
        }
        int cur = 0;
        for (int i = 1; i <= nums.size(); ++i) {
            if (nums.get(i - 1) == x) {
                ++cur;
                if (cur * 2 > i && (cnt - cur) * 2 > nums.size() - i) {
                    return i - 1;
                }
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2780_Minimum_Index_of_a_Valid_Split _tcSol = new Solution2780_Minimum_Index_of_a_Valid_Split();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,2,2]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 2, 2);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumIndex(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,1,3,1,1,1,7,1,2,1]");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 1, 3, 1, 1, 1, 7, 1, 2, 1);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumIndex(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [3,3,3,3,7,2,2]");
        try {
            List<Integer> nums = LeetCodeUtils.list(3, 3, 3, 3, 7, 2, 2);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumIndex(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}