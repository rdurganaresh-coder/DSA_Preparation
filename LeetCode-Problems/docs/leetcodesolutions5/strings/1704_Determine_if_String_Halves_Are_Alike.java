import util.*;

class Solution1704_Determine_if_String_Halves_Are_Alike {
    public boolean halvesAreAlike(String s) {
        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U');
        int n = s.length() >> 1;
        int cnt = 0;
        for (int i = 0; i < n; ++i) {
            cnt += vowels.contains(s.charAt(i)) ? 1 : 0;
            cnt -= vowels.contains(s.charAt(i + n)) ? 1 : 0;
        }
        return cnt == 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1704_Determine_if_String_Halves_Are_Alike _tcSol = new Solution1704_Determine_if_String_Halves_Are_Alike();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"book\"");
        try {
            String s = "book";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.halvesAreAlike(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"textbook\"");
        try {
            String s = "textbook";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.halvesAreAlike(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}