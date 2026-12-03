import util.*;

class Solution2800_Shortest_String_That_Contains_Three_Strings_2 {
    public String minimumString(String a, String b, String c) {
        String[] s = {a, b, c};
        int[][] perm = {{0, 1, 2}, {0, 2, 1}, {1, 0, 2}, {1, 2, 0}, {2, 1, 0}, {2, 0, 1}};
        String ans = "";
        for (var p : perm) {
            int i = p[0], j = p[1], k = p[2];
            String t = f(f(s[i], s[j]), s[k]);
            if ("".equals(ans) || t.length() < ans.length()
                || (t.length() == ans.length() && t.compareTo(ans) < 0)) {
                ans = t;
            }
        }
        return ans;
    }

    private String f(String s, String t) {
        if (s.contains(t)) {
            return s;
        }
        if (t.contains(s)) {
            return t;
        }
        char[] p = (t + "#" + s + "$").toCharArray();
        int n = p.length;
        int[] next = new int[n];
        next[0] = -1;
        for (int i = 2, j = 0; i < n;) {
            if (p[i - 1] == p[j]) {
                next[i++] = ++j;
            } else if (j > 0) {
                j = next[j];
            } else {
                next[i++] = 0;
            }
        }
        return s + t.substring(next[n - 1]);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2800_Shortest_String_That_Contains_Three_Strings_2 _tcSol = new Solution2800_Shortest_String_That_Contains_Three_Strings_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "a = \"abc\", b = \"bca\", c = \"aaa\"");
        try {
            String a = "abc";
            String b = "bca";
            String c = "aaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumString(a, b, c)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"aaabca\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "a = \"ab\", b = \"ba\", c = \"aba\"");
        try {
            String a = "ab";
            String b = "ba";
            String c = "aba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumString(a, b, c)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"aba\"");
        System.out.println();
    }
}
