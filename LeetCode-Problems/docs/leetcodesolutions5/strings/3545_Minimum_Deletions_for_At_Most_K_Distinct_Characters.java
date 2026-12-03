import util.*;

class Solution3545_Minimum_Deletions_for_At_Most_K_Distinct_Characters {
    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        Arrays.sort(cnt);
        int ans = 0;
        for (int i = 0; i + k < 26; ++i) {
            ans += cnt[i];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3545_Minimum_Deletions_for_At_Most_K_Distinct_Characters _tcSol = new Solution3545_Minimum_Deletions_for_At_Most_K_Distinct_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abc\", k = 2");
        try {
            String s = "abc";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletion(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aabb\", k = 2");
        try {
            String s = "aabb";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletion(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"yyyzz\", k = 1");
        try {
            String s = "yyyzz";
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletion(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}