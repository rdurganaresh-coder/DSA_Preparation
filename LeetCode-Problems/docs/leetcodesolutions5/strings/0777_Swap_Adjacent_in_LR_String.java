import util.*;

class Solution0777_Swap_Adjacent_in_LR_String {
    public boolean canTransform(String start, String end) {
        int n = start.length();
        int i = 0, j = 0;
        while (true) {
            while (i < n && start.charAt(i) == 'X') {
                ++i;
            }
            while (j < n && end.charAt(j) == 'X') {
                ++j;
            }
            if (i == n && j == n) {
                return true;
            }
            if (i == n || j == n || start.charAt(i) != end.charAt(j)) {
                return false;
            }
            if (start.charAt(i) == 'L' && i < j || start.charAt(i) == 'R' && i > j) {
                return false;
            }
            ++i;
            ++j;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0777_Swap_Adjacent_in_LR_String _tcSol = new Solution0777_Swap_Adjacent_in_LR_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "start = \"RXXLRXRXL\", result = \"XRLXXRRLX\"");
        try {
            String start = "RXXLRXRXL";
            String end = "XRLXXRRLX";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canTransform(start, end)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "start = \"X\", result = \"L\"");
        try {
            String start = "X";
            String end = "L";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canTransform(start, end)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}