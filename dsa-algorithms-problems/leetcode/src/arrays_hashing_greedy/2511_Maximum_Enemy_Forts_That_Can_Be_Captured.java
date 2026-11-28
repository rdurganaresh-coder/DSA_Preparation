package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2511_Maximum_Enemy_Forts_That_Can_Be_Captured {
    public int captureForts(int[] forts) {
        int n = forts.length;
        int ans = 0, i = 0;
        while (i < n) {
            int j = i + 1;
            if (forts[i] != 0) {
                while (j < n && forts[j] == 0) {
                    ++j;
                }
                if (j < n && forts[i] + forts[j] == 0) {
                    ans = Math.max(ans, j - i - 1);
                }
            }
            i = j;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2511_Maximum_Enemy_Forts_That_Can_Be_Captured _tcSol = new Solution2511_Maximum_Enemy_Forts_That_Can_Be_Captured();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "forts = [1,0,0,-1,0,0,0,0,1]");
        try {
            int[] forts = new int[]{1, 0, 0, -1, 0, 0, 0, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.captureForts(forts)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "forts = [0,0,1,-1]");
        try {
            int[] forts = new int[]{0, 0, 1, -1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.captureForts(forts)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}