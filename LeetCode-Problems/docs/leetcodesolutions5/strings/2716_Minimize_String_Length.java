import util.*;

class Solution2716_Minimize_String_Length {
    public int minimizedStringLength(String s) {
        Set<Character> ss = new HashSet<>();
        for (int i = 0; i < s.length(); ++i) {
            ss.add(s.charAt(i));
        }
        return ss.size();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2716_Minimize_String_Length _tcSol = new Solution2716_Minimize_String_Length();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aaabc\"");
        try {
            String s = "aaabc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimizedStringLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"cbbd\"");
        try {
            String s = "cbbd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimizedStringLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"baadccab\"");
        try {
            String s = "baadccab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimizedStringLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}