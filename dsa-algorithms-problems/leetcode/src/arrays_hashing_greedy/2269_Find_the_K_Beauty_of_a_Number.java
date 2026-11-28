package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2269_Find_the_K_Beauty_of_a_Number {
    public int divisorSubstrings(int num, int k) {
        int ans = 0;
        String s = "" + num;
        for (int i = 0; i < s.length() - k + 1; ++i) {
            int t = Integer.parseInt(s.substring(i, i + k));
            if (t != 0 && num % t == 0) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2269_Find_the_K_Beauty_of_a_Number _tcSol = new Solution2269_Find_the_K_Beauty_of_a_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 240, k = 2");
        try {
            int num = 240;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.divisorSubstrings(num, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 430043, k = 2");
        try {
            int num = 430043;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.divisorSubstrings(num, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}