package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1823_Find_the_Winner_of_the_Circular_Game {
    public int findTheWinner(int n, int k) {
        if (n == 1) {
            return 1;
        }
        int ans = (findTheWinner(n - 1, k) + k) % n;
        return ans == 0 ? n : ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1823_Find_the_Winner_of_the_Circular_Game _tcSol = new Solution1823_Find_the_Winner_of_the_Circular_Game();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 5, k = 2");
        try {
            int n = 5;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTheWinner(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 6, k = 5");
        try {
            int n = 6;
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTheWinner(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}