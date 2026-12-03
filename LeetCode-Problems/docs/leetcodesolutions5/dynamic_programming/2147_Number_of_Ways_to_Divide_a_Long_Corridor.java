import util.*;

class Solution2147_Number_of_Ways_to_Divide_a_Long_Corridor {
    private int n;
    private char[] s;
    private Integer[][] f;
    private final int mod = (int) 1e9 + 7;

    public int numberOfWays(String corridor) {
        s = corridor.toCharArray();
        n = s.length;
        f = new Integer[n][3];
        return dfs(0, 0);
    }

    private int dfs(int i, int k) {
        if (i >= n) {
            return k == 2 ? 1 : 0;
        }
        if (f[i][k] != null) {
            return f[i][k];
        }
        k += s[i] == 'S' ? 1 : 0;
        if (k > 2) {
            return 0;
        }
        int ans = dfs(i + 1, k);
        if (k == 2) {
            ans = (ans + dfs(i + 1, 0)) % mod;
        }
        return f[i][k] = ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2147_Number_of_Ways_to_Divide_a_Long_Corridor _tcSol = new Solution2147_Number_of_Ways_to_Divide_a_Long_Corridor();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "corridor = \"SSPPSPS\"");
        try {
            String corridor = "SSPPSPS";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfWays(corridor)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "corridor = \"PPSPSP\"");
        try {
            String corridor = "PPSPSP";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfWays(corridor)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "corridor = \"S\"");
        try {
            String corridor = "S";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfWays(corridor)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
