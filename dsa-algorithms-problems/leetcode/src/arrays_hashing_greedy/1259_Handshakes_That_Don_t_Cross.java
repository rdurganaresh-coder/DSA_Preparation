package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1259_Handshakes_That_Don_t_Cross {
    private int[] f;
    private final int mod = (int) 1e9 + 7;

    public int numberOfWays(int numPeople) {
        f = new int[numPeople + 1];
        return dfs(numPeople);
    }

    private int dfs(int i) {
        if (i < 2) {
            return 1;
        }
        if (f[i] != 0) {
            return f[i];
        }
        for (int l = 0; l < i; l += 2) {
            int r = i - l - 2;
            f[i] = (int) ((f[i] + (1L * dfs(l) * dfs(r) % mod)) % mod);
        }
        return f[i];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1259_Handshakes_That_Don_t_Cross _tcSol = new Solution1259_Handshakes_That_Don_t_Cross();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "numPeople = 4");
        try {
            int numPeople = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfWays(numPeople)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "numPeople = 6");
        try {
            int numPeople = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfWays(numPeople)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}