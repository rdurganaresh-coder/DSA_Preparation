import util.*;

class Solution2767_Partition_String_Into_Minimum_Beautiful_Substrings {
    private Integer[] f;
    private String s;
    private Set<Long> ss = new HashSet<>();
    private int n;

    public int minimumBeautifulSubstrings(String s) {
        n = s.length();
        this.s = s;
        f = new Integer[n];
        long x = 1;
        for (int i = 0; i <= n; ++i) {
            ss.add(x);
            x *= 5;
        }
        int ans = dfs(0);
        return ans > n ? -1 : ans;
    }

    private int dfs(int i) {
        if (i >= n) {
            return 0;
        }
        if (s.charAt(i) == '0') {
            return n + 1;
        }
        if (f[i] != null) {
            return f[i];
        }
        long x = 0;
        int ans = n + 1;
        for (int j = i; j < n; ++j) {
            x = x << 1 | (s.charAt(j) - '0');
            if (ss.contains(x)) {
                ans = Math.min(ans, 1 + dfs(j + 1));
            }
        }
        return f[i] = ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2767_Partition_String_Into_Minimum_Beautiful_Substrings _tcSol = new Solution2767_Partition_String_Into_Minimum_Beautiful_Substrings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1011\"");
        try {
            String s = "1011";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumBeautifulSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"111\"");
        try {
            String s = "111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumBeautifulSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"0\"");
        try {
            String s = "0";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumBeautifulSubstrings(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}