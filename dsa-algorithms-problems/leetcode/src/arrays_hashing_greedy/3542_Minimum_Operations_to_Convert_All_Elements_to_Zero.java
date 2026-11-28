package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3542_Minimum_Operations_to_Convert_All_Elements_to_Zero {
    public int minOperations(int[] nums) {
        Deque<Integer> stk = new ArrayDeque<>();
        int ans = 0;
        for (int x : nums) {
            while (!stk.isEmpty() && stk.peek() > x) {
                ans++;
                stk.pop();
            }
            if (x != 0 && (stk.isEmpty() || stk.peek() != x)) {
                stk.push(x);
            }
        }
        ans += stk.size();
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3542_Minimum_Operations_to_Convert_All_Elements_to_Zero _tcSol = new Solution3542_Minimum_Operations_to_Convert_All_Elements_to_Zero();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,2]");
        try {
            int[] nums = new int[]{0, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,1,2,1]");
        try {
            int[] nums = new int[]{3, 1, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,1,2,1,2]");
        try {
            int[] nums = new int[]{1, 2, 1, 2, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}
