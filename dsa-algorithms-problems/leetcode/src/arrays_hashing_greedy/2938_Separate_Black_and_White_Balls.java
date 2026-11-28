package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2938_Separate_Black_and_White_Balls {
    public long minimumSteps(String s) {
        long ans = 0;
        int cnt = 0;
        int n = s.length();
        for (int i = n - 1; i >= 0; --i) {
            if (s.charAt(i) == '1') {
                ++cnt;
                ans += n - i - cnt;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2938_Separate_Black_and_White_Balls _tcSol = new Solution2938_Separate_Black_and_White_Balls();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"101\"");
        try {
            String s = "101";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSteps(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"100\"");
        try {
            String s = "100";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSteps(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"0111\"");
        try {
            String s = "0111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSteps(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}