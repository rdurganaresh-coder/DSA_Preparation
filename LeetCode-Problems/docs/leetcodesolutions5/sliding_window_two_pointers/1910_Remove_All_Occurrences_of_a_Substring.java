import util.*;

class Solution1910_Remove_All_Occurrences_of_a_Substring {
    public String removeOccurrences(String s, String part) {
        while (s.contains(part)) {
            s = s.replaceFirst(part, "");
        }
        return s;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1910_Remove_All_Occurrences_of_a_Substring _tcSol = new Solution1910_Remove_All_Occurrences_of_a_Substring();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"daabcbaabcbc\", part = \"abc\"");
        try {
            String s = "daabcbaabcbc";
            String part = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeOccurrences(s, part)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"dab\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"axxxxyyyyb\", part = \"xy\"");
        try {
            String s = "axxxxyyyyb";
            String part = "xy";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeOccurrences(s, part)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"ab\"");
        System.out.println();
    }
}