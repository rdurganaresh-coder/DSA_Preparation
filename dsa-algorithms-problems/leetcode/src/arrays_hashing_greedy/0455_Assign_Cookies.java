package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0455_Assign_Cookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int m = g.length;
        int n = s.length;
        for (int i = 0, j = 0; i < m; ++i) {
            while (j < n && s[j] < g[i]) {
                ++j;
            }
            if (j++ >= n) {
                return i;
            }
        }
        return m;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0455_Assign_Cookies _tcSol = new Solution0455_Assign_Cookies();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "g = [1,2,3], s = [1,1]");
        try {
            int[] g = new int[]{1, 2, 3};
            int[] s = new int[]{1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findContentChildren(g, s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "g = [1,2], s = [1,2,3]");
        try {
            int[] g = new int[]{1, 2};
            int[] s = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findContentChildren(g, s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}