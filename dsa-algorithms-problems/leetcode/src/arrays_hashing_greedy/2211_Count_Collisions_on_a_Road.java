package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2211_Count_Collisions_on_a_Road {
    public int countCollisions(String directions) {
        char[] s = directions.toCharArray();
        int n = s.length;
        int l = 0, r = n - 1;
        while (l < n && s[l] == 'L') {
            ++l;
        }
        while (r >= 0 && s[r] == 'R') {
            --r;
        }
        int ans = r - l + 1;
        for (int i = l; i <= r; ++i) {
            ans -= s[i] == 'S' ? 1 : 0;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2211_Count_Collisions_on_a_Road _tcSol = new Solution2211_Count_Collisions_on_a_Road();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "directions = \"RLRSLL\"");
        try {
            String directions = "RLRSLL";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countCollisions(directions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "directions = \"LLRR\"");
        try {
            String directions = "LLRR";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countCollisions(directions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
