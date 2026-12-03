import util.*;

class Solution0028_Find_the_Index_of_the_First_Occurrence_in_a_String {
    public int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        for (int i = 0; i + m <= n; ++i) {
            if (haystack.substring(i, i + m).equals(needle)) {
                return i;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0028_Find_the_Index_of_the_First_Occurrence_in_a_String _tcSol = new Solution0028_Find_the_Index_of_the_First_Occurrence_in_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "haystack = \"sadbutsad\", needle = \"sad\"");
        try {
            String haystack = "sadbutsad";
            String needle = "sad";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.strStr(haystack, needle)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "haystack = \"leetcode\", needle = \"leeto\"");
        try {
            String haystack = "leetcode";
            String needle = "leeto";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.strStr(haystack, needle)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}
