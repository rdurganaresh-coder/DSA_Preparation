package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;


class Solution0771_Jewels_and_Stones {
    public int numJewelsInStones(String jewels, String stones) {
        int[] s = new int[128];
        for (char c : jewels.toCharArray()) {
            s[c] = 1;
        }
        int ans = 0;
        for (char c : stones.toCharArray()) {
            ans += s[c];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0771_Jewels_and_Stones _tcSol = new Solution0771_Jewels_and_Stones();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "jewels = \"aA\", stones = \"aAAbbbb\"");
        try {
            String jewels = "aA";
            String stones = "aAAbbbb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numJewelsInStones(jewels, stones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "jewels = \"z\", stones = \"ZZ\"");
        try {
            String jewels = "z";
            String stones = "ZZ";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numJewelsInStones(jewels, stones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}