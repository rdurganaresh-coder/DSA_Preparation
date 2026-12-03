import util.*;

class Solution3146_Permutation_Difference_between_Two_Strings {
    public int findPermutationDifference(String s, String t) {
        int[] d = new int[26];
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            d[s.charAt(i) - 'a'] = i;
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            ans += Math.abs(d[t.charAt(i) - 'a'] - i);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3146_Permutation_Difference_between_Two_Strings _tcSol = new Solution3146_Permutation_Difference_between_Two_Strings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abc\", t = \"bac\"");
        try {
            String s = "abc";
            String t = "bac";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findPermutationDifference(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcde\", t = \"edbac\"");
        try {
            String s = "abcde";
            String t = "edbac";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findPermutationDifference(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}