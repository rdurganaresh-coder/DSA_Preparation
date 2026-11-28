package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution0632_Smallest_Range_Covering_Elements_from_K_Lists {
    public int[] smallestRange(List<List<Integer>> nums) {
        int n = 0;
        for (var v : nums) {
            n += v.size();
        }
        int[][] t = new int[n][2];
        int k = nums.size();
        for (int i = 0, j = 0; i < k; ++i) {
            for (int x : nums.get(i)) {
                t[j++] = new int[] {x, i};
            }
        }
        Arrays.sort(t, (a, b) -> a[0] - b[0]);
        int j = 0;
        Map<Integer, Integer> cnt = new HashMap<>();
        int[] ans = new int[] {-1000000, 1000000};
        for (int[] e : t) {
            int b = e[0];
            int v = e[1];
            cnt.merge(v, 1, Integer::sum);
            while (cnt.size() == k) {
                int a = t[j][0];
                int w = t[j][1];
                int x = b - a - (ans[1] - ans[0]);
                if (x < 0 || (x == 0 && a < ans[0])) {
                    ans[0] = a;
                    ans[1] = b;
                }
                if (cnt.merge(w, -1, Integer::sum) == 0) {
                    cnt.remove(w);
                }
                ++j;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0632_Smallest_Range_Covering_Elements_from_K_Lists _tcSol = new Solution0632_Smallest_Range_Covering_Elements_from_K_Lists();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]");
        try {
            List<List<Integer>> nums = LeetCodeUtils.list(LeetCodeUtils.list(4, 10, 15, 24, 26), LeetCodeUtils.list(0, 9, 12, 20), LeetCodeUtils.list(5, 18, 22, 30));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestRange(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[20,24]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [[1,2,3],[1,2,3],[1,2,3]]");
        try {
            List<List<Integer>> nums = LeetCodeUtils.list(LeetCodeUtils.list(1, 2, 3), LeetCodeUtils.list(1, 2, 3), LeetCodeUtils.list(1, 2, 3));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestRange(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1]");
        System.out.println();
    }
}
