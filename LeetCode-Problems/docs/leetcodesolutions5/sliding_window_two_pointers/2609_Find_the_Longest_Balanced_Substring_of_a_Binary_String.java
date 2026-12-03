import util.*;

class Solution2609_Find_the_Longest_Balanced_Substring_of_a_Binary_String {
    public int findTheLongestBalancedSubstring(String s) {
        int n = s.length();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (check(s, i, j)) {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }
        return ans;
    }

    private boolean check(String s, int i, int j) {
        int cnt = 0;
        for (int k = i; k <= j; ++k) {
            if (s.charAt(k) == '1') {
                ++cnt;
            } else if (cnt > 0) {
                return false;
            }
        }
        return cnt * 2 == j - i + 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2609_Find_the_Longest_Balanced_Substring_of_a_Binary_String _tcSol = new Solution2609_Find_the_Longest_Balanced_Substring_of_a_Binary_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"01000111\"");
        try {
            String s = "01000111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTheLongestBalancedSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"00111\"");
        try {
            String s = "00111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTheLongestBalancedSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"111\"");
        try {
            String s = "111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTheLongestBalancedSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}