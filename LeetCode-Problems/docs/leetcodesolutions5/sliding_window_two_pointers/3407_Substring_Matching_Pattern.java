import util.*;

class Solution3407_Substring_Matching_Pattern {
    public boolean hasMatch(String s, String p) {
        int i = 0;
        for (String t : p.split("\\*")) {
            int j = s.indexOf(t, i);
            if (j == -1) {
                return false;
            }
            i = j + t.length();
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3407_Substring_Matching_Pattern _tcSol = new Solution3407_Substring_Matching_Pattern();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"leetcode\", p = \"ee*e\"");
        try {
            String s = "leetcode";
            String p = "ee*e";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasMatch(s, p)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"car\", p = \"c*v\"");
        try {
            String s = "car";
            String p = "c*v";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasMatch(s, p)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"luck\", p = \"u*\"");
        try {
            String s = "luck";
            String p = "u*";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasMatch(s, p)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}
