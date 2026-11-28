package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0920_Number_of_Music_Playlists {
    public int numMusicPlaylists(int n, int goal, int k) {
        final int mod = (int) 1e9 + 7;
        long[][] f = new long[goal + 1][n + 1];
        f[0][0] = 1;
        for (int i = 1; i <= goal; ++i) {
            for (int j = 1; j <= n; ++j) {
                f[i][j] = f[i - 1][j - 1] * (n - j + 1);
                if (j > k) {
                    f[i][j] += f[i - 1][j] * (j - k);
                }
                f[i][j] %= mod;
            }
        }
        return (int) f[goal][n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0920_Number_of_Music_Playlists _tcSol = new Solution0920_Number_of_Music_Playlists();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 3, goal = 3, k = 1");
        try {
            int n = 3;
            int goal = 3;
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numMusicPlaylists(n, goal, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 2, goal = 3, k = 0");
        try {
            int n = 2;
            int goal = 3;
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numMusicPlaylists(n, goal, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 2, goal = 3, k = 1");
        try {
            int n = 2;
            int goal = 3;
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numMusicPlaylists(n, goal, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}