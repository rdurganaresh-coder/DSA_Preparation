import util.*;

class Solution1698_Number_of_Distinct_Substrings_in_a_String_2 {
    public int countDistinct(String s) {
        int base = 131;
        int n = s.length();
        long[] p = new long[n + 10];
        long[] h = new long[n + 10];
        p[0] = 1;
        for (int i = 0; i < n; ++i) {
            p[i + 1] = p[i] * base;
            h[i + 1] = h[i] * base + s.charAt(i);
        }
        Set<Long> ss = new HashSet<>();
        for (int i = 1; i <= n; ++i) {
            for (int j = i; j <= n; ++j) {
                long t = h[j] - h[i - 1] * p[j - i + 1];
                ss.add(t);
            }
        }
        return ss.size();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1698_Number_of_Distinct_Substrings_in_a_String_2 _tcSol = new Solution1698_Number_of_Distinct_Substrings_in_a_String_2();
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