package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;


class Solution3208_Alternating_Groups_II {
    public int numberOfAlternatingGroups(int[] colors, int k) {
        int n = colors.length;
        int ans = 0, cnt = 0;
        for (int i = 0; i < n << 1; ++i) {
            if (i > 0 && colors[i % n] == colors[(i - 1) % n]) {
                cnt = 1;
            } else {
                ++cnt;
            }
            ans += i >= n && cnt >= k ? 1 : 0;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3208_Alternating_Groups_II _tcSol = new Solution3208_Alternating_Groups_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "colors = [0,1,0,1,0], k = 3");
        try {
            int[] colors = new int[]{0, 1, 0, 1, 0};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfAlternatingGroups(colors, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "colors = [0,1,0,0,1,0,1], k = 6");
        try {
            int[] colors = new int[]{0, 1, 0, 0, 1, 0, 1};
            int k = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfAlternatingGroups(colors, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "colors = [1,1,0,1], k = 4");
        try {
            int[] colors = new int[]{1, 1, 0, 1};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfAlternatingGroups(colors, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}