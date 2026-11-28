package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1275_Find_Winner_on_a_Tic_Tac_Toe_Game {
    public String tictactoe(int[][] moves) {
        int n = moves.length;
        int[] cnt = new int[8];
        for (int k = n - 1; k >= 0; k -= 2) {
            int i = moves[k][0], j = moves[k][1];
            cnt[i]++;
            cnt[j + 3]++;
            if (i == j) {
                cnt[6]++;
            }
            if (i + j == 2) {
                cnt[7]++;
            }
            if (cnt[i] == 3 || cnt[j + 3] == 3 || cnt[6] == 3 || cnt[7] == 3) {
                return k % 2 == 0 ? "A" : "B";
            }
        }
        return n == 9 ? "Draw" : "Pending";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1275_Find_Winner_on_a_Tic_Tac_Toe_Game _tcSol = new Solution1275_Find_Winner_on_a_Tic_Tac_Toe_Game();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "moves = [[0,0],[2,0],[1,1],[2,1],[2,2]]");
        try {
            int[][] moves = new int[][]{new int[]{0, 0}, new int[]{2, 0}, new int[]{1, 1}, new int[]{2, 1}, new int[]{2, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.tictactoe(moves)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"A\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "moves = [[0,0],[1,1],[0,1],[0,2],[1,0],[2,0]]");
        try {
            int[][] moves = new int[][]{new int[]{0, 0}, new int[]{1, 1}, new int[]{0, 1}, new int[]{0, 2}, new int[]{1, 0}, new int[]{2, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.tictactoe(moves)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"B\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "moves = [[0,0],[1,1],[2,0],[1,0],[1,2],[2,1],[0,1],[0,2],[2,2]]");
        try {
            int[][] moves = new int[][]{new int[]{0, 0}, new int[]{1, 1}, new int[]{2, 0}, new int[]{1, 0}, new int[]{1, 2}, new int[]{2, 1}, new int[]{0, 1}, new int[]{0, 2}, new int[]{2, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.tictactoe(moves)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Draw\"");
        System.out.println();
    }
}