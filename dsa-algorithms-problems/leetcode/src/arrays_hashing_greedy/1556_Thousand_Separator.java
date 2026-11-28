package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1556_Thousand_Separator {
    public String thousandSeparator(int n) {
        int cnt = 0;
        StringBuilder ans = new StringBuilder();
        while (true) {
            int v = n % 10;
            n /= 10;
            ans.append(v);
            ++cnt;
            if (n == 0) {
                break;
            }
            if (cnt == 3) {
                ans.append('.');
                cnt = 0;
            }
        }
        return ans.reverse().toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1556_Thousand_Separator _tcSol = new Solution1556_Thousand_Separator();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 987");
        try {
            int n = 987;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.thousandSeparator(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"987\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 1234");
        try {
            int n = 1234;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.thousandSeparator(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"1.234\"");
        System.out.println();
    }
}