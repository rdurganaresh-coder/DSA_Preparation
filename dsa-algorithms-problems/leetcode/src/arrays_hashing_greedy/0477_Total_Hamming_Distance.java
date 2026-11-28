package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0477_Total_Hamming_Distance {
    public int totalHammingDistance(int[] nums) {
        int ans = 0, n = nums.length;
        for (int i = 0; i < 32; ++i) {
            int a = 0;
            for (int x : nums) {
                a += (x >> i & 1);
            }
            int b = n - a;
            ans += a * b;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0477_Total_Hamming_Distance _tcSol = new Solution0477_Total_Hamming_Distance();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,14,2]");
        try {
            int[] nums = new int[]{4, 14, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.totalHammingDistance(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,14,4]");
        try {
            int[] nums = new int[]{4, 14, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.totalHammingDistance(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}