import util.*;

class Solution2433_Find_The_Original_Array_of_Prefix_Xor {
    public int[] findArray(int[] pref) {
        int n = pref.length;
        int[] ans = new int[n];
        ans[0] = pref[0];
        for (int i = 1; i < n; ++i) {
            ans[i] = pref[i - 1] ^ pref[i];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2433_Find_The_Original_Array_of_Prefix_Xor _tcSol = new Solution2433_Find_The_Original_Array_of_Prefix_Xor();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "pref = [5,2,0,3,1]");
        try {
            int[] pref = new int[]{5, 2, 0, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findArray(pref)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,7,2,3,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "pref = [13]");
        try {
            int[] pref = new int[]{13};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findArray(pref)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[13]");
        System.out.println();
    }
}