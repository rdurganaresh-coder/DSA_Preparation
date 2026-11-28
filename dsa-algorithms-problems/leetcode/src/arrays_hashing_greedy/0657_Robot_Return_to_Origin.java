package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0657_Robot_Return_to_Origin {
    public boolean judgeCircle(String moves) {
        int x = 0, y = 0;
        for (char c : moves.toCharArray()) {
            switch (c) {
                case 'U' -> y++;
                case 'D' -> y--;
                case 'L' -> x--;
                case 'R' -> x++;
            }
        }
        return x == 0 && y == 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0657_Robot_Return_to_Origin _tcSol = new Solution0657_Robot_Return_to_Origin();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "moves = \"UD\"");
        try {
            String moves = "UD";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.judgeCircle(moves)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "moves = \"LL\"");
        try {
            String moves = "LL";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.judgeCircle(moves)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
