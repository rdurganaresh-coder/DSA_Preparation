package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1788_Maximize_the_Beauty_of_the_Garden {
    public int maximumBeauty(int[] flowers) {
        int n = flowers.length;
        int[] s = new int[n + 1];
        Map<Integer, Integer> d = new HashMap<>();
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; ++i) {
            int v = flowers[i];
            if (d.containsKey(v)) {
                ans = Math.max(ans, s[i] - s[d.get(v) + 1] + v * 2);
            } else {
                d.put(v, i);
            }
            s[i + 1] = s[i] + Math.max(v, 0);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1788_Maximize_the_Beauty_of_the_Garden _tcSol = new Solution1788_Maximize_the_Beauty_of_the_Garden();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "flowers = [1,2,3,1,2]");
        try {
            int[] flowers = new int[]{1, 2, 3, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumBeauty(flowers)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "flowers = [100,1,1,-3,1]");
        try {
            int[] flowers = new int[]{100, 1, 1, -3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumBeauty(flowers)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "flowers = [-1,-2,0,-1]");
        try {
            int[] flowers = new int[]{-1, -2, 0, -1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumBeauty(flowers)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-2");
        System.out.println();
    }
}