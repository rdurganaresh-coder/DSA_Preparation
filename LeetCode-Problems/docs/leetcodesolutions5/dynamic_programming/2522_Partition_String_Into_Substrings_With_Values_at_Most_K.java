import util.*;

class Solution2522_Partition_String_Into_Substrings_With_Values_at_Most_K {
    private Integer[] f;
    private int n;
    private String s;
    private int k;
    private int inf = 1 << 30;

    public int minimumPartition(String s, int k) {
        n = s.length();
        f = new Integer[n];
        this.s = s;
        this.k = k;
        int ans = dfs(0);
        return ans < inf ? ans : -1;
    }

    private int dfs(int i) {
        if (i >= n) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        int res = inf;
        long v = 0;
        for (int j = i; j < n; ++j) {
            v = v * 10 + (s.charAt(j) - '0');
            if (v > k) {
                break;
            }
            res = Math.min(res, dfs(j + 1));
        }
        return f[i] = res + 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2522_Partition_String_Into_Substrings_With_Values_at_Most_K _tcSol = new Solution2522_Partition_String_Into_Substrings_With_Values_at_Most_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"165462\", k = 60");
        try {
            String s = "165462";
            int k = 60;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPartition(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"238182\", k = 5");
        try {
            String s = "238182";
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPartition(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}
