import util.*;

class Solution1876_Substrings_of_Size_Three_with_Distinct_Characters {
    public int countGoodSubstrings(String s) {
        int ans = 0;
        int n = s.length();
        for (int l = 0, r = 0, mask = 0; r < n; ++r) {
            int x = s.charAt(r) - 'a';
            while ((mask >> x & 1) == 1) {
                int y = s.charAt(l++) - 'a';
                mask ^= 1 << y;
            }
            mask |= 1 << x;
            ans += r - l + 1 >= 3 ? 1 : 0;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1876_Substrings_of_Size_Three_with_Distinct_Characters _tcSol = new Solution1876_Substrings_of_Size_Three_with_Distinct_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"xyzzaz\"");
        try {
            String s = "xyzzaz";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGoodSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aababcabc\"");
        try {
            String s = "aababcabc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countGoodSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}
