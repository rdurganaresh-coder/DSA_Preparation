import util.*;

class Solution1781_Sum_of_Beauty_of_All_Substrings {
    public int beautySum(String s) {
        int ans = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            int[] cnt = new int[26];
            for (int j = i; j < n; ++j) {
                ++cnt[s.charAt(j) - 'a'];
                int mi = 1000, mx = 0;
                for (int v : cnt) {
                    if (v > 0) {
                        mi = Math.min(mi, v);
                        mx = Math.max(mx, v);
                    }
                }
                ans += mx - mi;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1781_Sum_of_Beauty_of_All_Substrings _tcSol = new Solution1781_Sum_of_Beauty_of_All_Substrings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aabcb\"");
        try {
            String s = "aabcb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.beautySum(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aabcbaa\"");
        try {
            String s = "aabcbaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.beautySum(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "17");
        System.out.println();
    }
}