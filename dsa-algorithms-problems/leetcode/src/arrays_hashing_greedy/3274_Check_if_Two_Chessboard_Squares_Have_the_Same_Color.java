package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3274_Check_if_Two_Chessboard_Squares_Have_the_Same_Color {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        int x = coordinate1.charAt(0) - coordinate2.charAt(0);
        int y = coordinate1.charAt(1) - coordinate2.charAt(1);
        return (x + y) % 2 == 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3274_Check_if_Two_Chessboard_Squares_Have_the_Same_Color _tcSol = new Solution3274_Check_if_Two_Chessboard_Squares_Have_the_Same_Color();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "coordinate1 = \"a1\", coordinate2 = \"c3\"");
        try {
            String coordinate1 = "a1";
            String coordinate2 = "c3";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkTwoChessboards(coordinate1, coordinate2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "coordinate1 = \"a1\", coordinate2 = \"h3\"");
        try {
            String coordinate1 = "a1";
            String coordinate2 = "h3";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkTwoChessboards(coordinate1, coordinate2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
