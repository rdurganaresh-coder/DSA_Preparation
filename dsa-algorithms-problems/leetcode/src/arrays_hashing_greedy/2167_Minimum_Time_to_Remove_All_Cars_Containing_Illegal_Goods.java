package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2167_Minimum_Time_to_Remove_All_Cars_Containing_Illegal_Goods {
    public int minimumTime(String s) {
        int n = s.length();
        int[] pre = new int[n + 1];
        int[] suf = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            pre[i + 1] = s.charAt(i) == '0' ? pre[i] : Math.min(pre[i] + 2, i + 1);
        }
        for (int i = n - 1; i >= 0; --i) {
            suf[i] = s.charAt(i) == '0' ? suf[i + 1] : Math.min(suf[i + 1] + 2, n - i);
        }
        int ans = Integer.MAX_VALUE;
        for (int i = 1; i <= n; ++i) {
            ans = Math.min(ans, pre[i] + suf[i]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2167_Minimum_Time_to_Remove_All_Cars_Containing_Illegal_Goods _tcSol = new Solution2167_Minimum_Time_to_Remove_All_Cars_Containing_Illegal_Goods();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1100101\"");
        try {
            String s = "1100101";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumTime(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"0010\"");
        try {
            String s = "0010";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumTime(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}