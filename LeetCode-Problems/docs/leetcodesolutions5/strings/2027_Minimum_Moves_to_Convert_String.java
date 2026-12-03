import util.*;

class Solution2027_Minimum_Moves_to_Convert_String {
    public int minimumMoves(String s) {
        int ans = 0;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == 'X') {
                ++ans;
                i += 2;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2027_Minimum_Moves_to_Convert_String _tcSol = new Solution2027_Minimum_Moves_to_Convert_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"XXX\"");
        try {
            String s = "XXX";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumMoves(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"XXOX\"");
        try {
            String s = "XXOX";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumMoves(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"OOOO\"");
        try {
            String s = "OOOO";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumMoves(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}