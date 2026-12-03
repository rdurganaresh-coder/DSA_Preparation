import util.*;

class Solution3222_Find_the_Winning_Player_in_Coin_Game {
    public String losingPlayer(int x, int y) {
        int k = Math.min(x / 2, y / 8);
        x -= k * 2;
        y -= k * 8;
        return x > 0 && y >= 4 ? "Alice" : "Bob";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3222_Find_the_Winning_Player_in_Coin_Game _tcSol = new Solution3222_Find_the_Winning_Player_in_Coin_Game();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "x = 2, y = 7");
        try {
            int x = 2;
            int y = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.losingPlayer(x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Alice\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "x = 4, y = 11");
        try {
            int x = 4;
            int y = 11;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.losingPlayer(x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Bob\"");
        System.out.println();
    }
}