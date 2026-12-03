import util.*;

class Solution1698_Number_of_Distinct_Substrings_in_a_String {
    public int countDistinct(String s) {
        Set<String> ss = new HashSet<>();
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j <= n; ++j) {
                ss.add(s.substring(i, j));
            }
        }
        return ss.size();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1698_Number_of_Distinct_Substrings_in_a_String _tcSol = new Solution1698_Number_of_Distinct_Substrings_in_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aabbaba\"");
        try {
            String s = "aabbaba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countDistinct(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "21");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcdefg\"");
        try {
            String s = "abcdefg";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countDistinct(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "28");
        System.out.println();
    }
}