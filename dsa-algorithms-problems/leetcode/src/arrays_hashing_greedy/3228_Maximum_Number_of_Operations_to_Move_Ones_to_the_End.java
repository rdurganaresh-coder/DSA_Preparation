package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3228_Maximum_Number_of_Operations_to_Move_Ones_to_the_End {
    public int maxOperations(String s) {
        int ans = 0, cnt = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '1') {
                ++cnt;
            } else if (i > 0 && s.charAt(i - 1) == '1') {
                ans += cnt;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3228_Maximum_Number_of_Operations_to_Move_Ones_to_the_End _tcSol = new Solution3228_Maximum_Number_of_Operations_to_Move_Ones_to_the_End();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1001101\"");
        try {
            String s = "1001101";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxOperations(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"00111\"");
        try {
            String s = "00111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxOperations(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}