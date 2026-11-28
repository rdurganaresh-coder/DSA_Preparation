package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2268_Minimum_Number_of_Keypresses {
    public int minimumKeypresses(String s) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        Arrays.sort(cnt);
        int ans = 0, k = 1;
        for (int i = 1; i <= 26; ++i) {
            ans += k * cnt[26 - i];
            if (i % 9 == 0) {
                ++k;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2268_Minimum_Number_of_Keypresses _tcSol = new Solution2268_Minimum_Number_of_Keypresses();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"apple\"");
        try {
            String s = "apple";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumKeypresses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcdefghijkl\"");
        try {
            String s = "abcdefghijkl";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumKeypresses(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();
    }
}