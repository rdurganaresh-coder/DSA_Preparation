import util.*;

class Solution1750_Minimum_Length_of_String_After_Deleting_Similar_Ends {
    public int minimumLength(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j && s.charAt(i) == s.charAt(j)) {
            while (i + 1 < j && s.charAt(i) == s.charAt(i + 1)) {
                ++i;
            }
            while (i < j - 1 && s.charAt(j) == s.charAt(j - 1)) {
                --j;
            }
            ++i;
            --j;
        }
        return Math.max(0, j - i + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1750_Minimum_Length_of_String_After_Deleting_Similar_Ends _tcSol = new Solution1750_Minimum_Length_of_String_After_Deleting_Similar_Ends();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"ca\"");
        try {
            String s = "ca";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"cabaabac\"");
        try {
            String s = "cabaabac";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"aabccabba\"");
        try {
            String s = "aabccabba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}