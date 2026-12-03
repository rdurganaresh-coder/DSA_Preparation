import util.*;

class Solution1638_Count_Substrings_That_Differ_by_One_Character {
    public int countSubstrings(String s, String t) {
        int ans = 0;
        int m = s.length(), n = t.length();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (s.charAt(i) != t.charAt(j)) {
                    int l = 0, r = 0;
                    while (i - l > 0 && j - l > 0 && s.charAt(i - l - 1) == t.charAt(j - l - 1)) {
                        ++l;
                    }
                    while (i + r + 1 < m && j + r + 1 < n
                        && s.charAt(i + r + 1) == t.charAt(j + r + 1)) {
                        ++r;
                    }
                    ans += (l + 1) * (r + 1);
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1638_Count_Substrings_That_Differ_by_One_Character _tcSol = new Solution1638_Count_Substrings_That_Differ_by_One_Character();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aba\", t = \"baba\"");
        try {
            String s = "aba";
            String t = "baba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubstrings(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"ab\", t = \"bb\"");
        try {
            String s = "ab";
            String t = "bb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubstrings(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}