import util.*;

class Solution1941_Check_if_All_Characters_Have_Equal_Number_of_Occurrences {
    public boolean areOccurrencesEqual(String s) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        int v = 0;
        for (int x : cnt) {
            if (x == 0) {
                continue;
            }
            if (v > 0 && v != x) {
                return false;
            }
            v = x;
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1941_Check_if_All_Characters_Have_Equal_Number_of_Occurrences _tcSol = new Solution1941_Check_if_All_Characters_Have_Equal_Number_of_Occurrences();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abacbc\"");
        try {
            String s = "abacbc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.areOccurrencesEqual(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aaabb\"");
        try {
            String s = "aaabb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.areOccurrencesEqual(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
