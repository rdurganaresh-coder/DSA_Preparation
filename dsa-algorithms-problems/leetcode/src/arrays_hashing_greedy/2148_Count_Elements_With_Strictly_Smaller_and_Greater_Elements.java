package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2148_Count_Elements_With_Strictly_Smaller_and_Greater_Elements {
    public int countElements(int[] nums) {
        int mi = Arrays.stream(nums).min().getAsInt();
        int mx = Arrays.stream(nums).max().getAsInt();
        int ans = 0;
        for (int x : nums) {
            if (mi < x && x < mx) {
                ans++;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2148_Count_Elements_With_Strictly_Smaller_and_Greater_Elements _tcSol = new Solution2148_Count_Elements_With_Strictly_Smaller_and_Greater_Elements();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [11,7,2,15]");
        try {
            int[] nums = new int[]{11, 7, 2, 15};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countElements(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-3,3,3,90]");
        try {
            int[] nums = new int[]{-3, 3, 3, 90};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countElements(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}
