import util.*;

class Solution3438_Find_Valid_Pair_of_Adjacent_Digits_in_String {
    public String findValidPair(String s) {
        int[] cnt = new int[10];
        for (char c : s.toCharArray()) {
            ++cnt[c - '0'];
        }
        for (int i = 1; i < s.length(); ++i) {
            int x = s.charAt(i - 1) - '0';
            int y = s.charAt(i) - '0';
            if (x != y && cnt[x] == x && cnt[y] == y) {
                return s.substring(i - 1, i + 1);
            }
        }
        return "";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3438_Find_Valid_Pair_of_Adjacent_Digits_in_String _tcSol = new Solution3438_Find_Valid_Pair_of_Adjacent_Digits_in_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"2523533\"");
        try {
            String s = "2523533";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findValidPair(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"23\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"221\"");
        try {
            String s = "221";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findValidPair(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"21\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"22\"");
        try {
            String s = "22";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findValidPair(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"\"");
        System.out.println();
    }
}
