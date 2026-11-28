package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1419_Minimum_Number_of_Frogs_Croaking {
    public int minNumberOfFrogs(String croakOfFrogs) {
        int n = croakOfFrogs.length();
        if (n % 5 != 0) {
            return -1;
        }
        int[] idx = new int[26];
        String s = "croak";
        for (int i = 0; i < 5; ++i) {
            idx[s.charAt(i) - 'a'] = i;
        }
        int[] cnt = new int[5];
        int ans = 0, x = 0;
        for (int k = 0; k < n; ++k) {
            int i = idx[croakOfFrogs.charAt(k) - 'a'];
            ++cnt[i];
            if (i == 0) {
                ans = Math.max(ans, ++x);
            } else {
                if (--cnt[i - 1] < 0) {
                    return -1;
                }
                if (i == 4) {
                    --x;
                }
            }
        }
        return x > 0 ? -1 : ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1419_Minimum_Number_of_Frogs_Croaking _tcSol = new Solution1419_Minimum_Number_of_Frogs_Croaking();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "croakOfFrogs = \"croakcroak\"");
        try {
            String croakOfFrogs = "croakcroak";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minNumberOfFrogs(croakOfFrogs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "croakOfFrogs = \"crcoakroak\"");
        try {
            String croakOfFrogs = "crcoakroak";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minNumberOfFrogs(croakOfFrogs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "croakOfFrogs = \"croakcrook\"");
        try {
            String croakOfFrogs = "croakcrook";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minNumberOfFrogs(croakOfFrogs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}