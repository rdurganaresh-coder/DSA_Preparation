package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0137_Single_Number_II {
    public int singleNumber(int[] nums) {
        int ans = 0;
        for (int i = 0; i < 32; i++) {
            int cnt = 0;
            for (int num : nums) {
                cnt += num >> i & 1;
            }
            cnt %= 3;
            ans |= cnt << i;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0137_Single_Number_II _tcSol = new Solution0137_Single_Number_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,2,3,2]");
        try {
            int[] nums = new int[]{2, 2, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.singleNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,1,0,1,0,1,99]");
        try {
            int[] nums = new int[]{0, 1, 0, 1, 0, 1, 99};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.singleNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "99");
        System.out.println();
    }
}