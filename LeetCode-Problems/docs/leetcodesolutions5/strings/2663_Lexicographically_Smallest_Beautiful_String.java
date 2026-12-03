import util.*;

class Solution2663_Lexicographically_Smallest_Beautiful_String {
    public String smallestBeautifulString(String s, int k) {
        int n = s.length();
        char[] cs = s.toCharArray();
        for (int i = n - 1; i >= 0; --i) {
            int p = cs[i] - 'a' + 1;
            for (int j = p; j < k; ++j) {
                char c = (char) ('a' + j);
                if ((i > 0 && cs[i - 1] == c) || (i > 1 && cs[i - 2] == c)) {
                    continue;
                }
                cs[i] = c;
                for (int l = i + 1; l < n; ++l) {
                    for (int m = 0; m < k; ++m) {
                        c = (char) ('a' + m);
                        if ((l > 0 && cs[l - 1] == c) || (l > 1 && cs[l - 2] == c)) {
                            continue;
                        }
                        cs[l] = c;
                        break;
                    }
                }
                return String.valueOf(cs);
            }
        }
        return "";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2663_Lexicographically_Smallest_Beautiful_String _tcSol = new Solution2663_Lexicographically_Smallest_Beautiful_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abcz\", k = 26");
        try {
            String s = "abcz";
            int k = 26;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestBeautifulString(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abda\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"dc\", k = 4");
        try {
            String s = "dc";
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestBeautifulString(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"\"");
        System.out.println();
    }
}