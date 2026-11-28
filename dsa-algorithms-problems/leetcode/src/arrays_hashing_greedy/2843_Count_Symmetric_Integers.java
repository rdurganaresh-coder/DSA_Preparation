package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2843_Count_Symmetric_Integers {
    public int countSymmetricIntegers(int low, int high) {
        int ans = 0;
        for (int x = low; x <= high; ++x) {
            ans += f(x);
        }
        return ans;
    }

    private int f(int x) {
        String s = "" + x;
        int n = s.length();
        if (n % 2 == 1) {
            return 0;
        }
        int a = 0, b = 0;
        for (int i = 0; i < n / 2; ++i) {
            a += s.charAt(i) - '0';
        }
        for (int i = n / 2; i < n; ++i) {
            b += s.charAt(i) - '0';
        }
        return a == b ? 1 : 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2843_Count_Symmetric_Integers _tcSol = new Solution2843_Count_Symmetric_Integers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "low = 1, high = 100");
        try {
            int low = 1;
            int high = 100;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSymmetricIntegers(low, high)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "low = 1200, high = 1230");
        try {
            int low = 1200;
            int high = 1230;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSymmetricIntegers(low, high)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}