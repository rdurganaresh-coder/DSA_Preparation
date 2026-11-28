package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2038_Remove_Colored_Pieces_if_Both_Neighbors_are_the_Same_Color {
    public boolean winnerOfGame(String colors) {
        int n = colors.length();
        int a = 0, b = 0;
        for (int i = 0, j = 0; i < n; i = j) {
            while (j < n && colors.charAt(j) == colors.charAt(i)) {
                ++j;
            }
            int m = j - i - 2;
            if (m > 0) {
                if (colors.charAt(i) == 'A') {
                    a += m;
                } else {
                    b += m;
                }
            }
        }
        return a > b;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2038_Remove_Colored_Pieces_if_Both_Neighbors_are_the_Same_Color _tcSol = new Solution2038_Remove_Colored_Pieces_if_Both_Neighbors_are_the_Same_Color();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "colors = \"AAABABB\"");
        try {
            String colors = "AAABABB";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.winnerOfGame(colors)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "colors = \"AA\"");
        try {
            String colors = "AA";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.winnerOfGame(colors)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "colors = \"ABBBBBBBAAA\"");
        try {
            String colors = "ABBBBBBBAAA";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.winnerOfGame(colors)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}