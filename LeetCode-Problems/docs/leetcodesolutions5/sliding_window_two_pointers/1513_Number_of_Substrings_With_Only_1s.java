import util.*;

class Solution1513_Number_of_Substrings_With_Only_1s {
    public int numSub(String s) {
        final int mod = 1_000_000_007;
        int ans = 0, cur = 0;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == '0') {
                cur = 0;
            } else {
                cur++;
                ans = (ans + cur) % mod;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1513_Number_of_Substrings_With_Only_1s _tcSol = new Solution1513_Number_of_Substrings_With_Only_1s();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"0110111\"");
        try {
            String s = "0110111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSub(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"101\"");
        try {
            String s = "101";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSub(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"111111\"");
        try {
            String s = "111111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSub(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "21");
        System.out.println();
    }
}
