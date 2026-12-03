import util.*;

class Solution3227_Vowels_Game_in_a_String {
    public boolean doesAliceWin(String s) {
        for (int i = 0; i < s.length(); ++i) {
            if ("aeiou".indexOf(s.charAt(i)) != -1) {
                return true;
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3227_Vowels_Game_in_a_String _tcSol = new Solution3227_Vowels_Game_in_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"leetcoder\"");
        try {
            String s = "leetcoder";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.doesAliceWin(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"bbcd\"");
        try {
            String s = "bbcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.doesAliceWin(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}