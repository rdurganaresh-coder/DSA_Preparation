import util.*;

class Solution3248_Snake_in_Matrix {
    public int finalPositionOfSnake(int n, List<String> commands) {
        int x = 0, y = 0;
        for (var c : commands) {
            switch (c.charAt(0)) {
                case 'U' -> x--;
                case 'D' -> x++;
                case 'L' -> y--;
                case 'R' -> y++;
            }
        }
        return x * n + y;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3248_Snake_in_Matrix _tcSol = new Solution3248_Snake_in_Matrix();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 2, commands = [\"RIGHT\",\"DOWN\"]");
        try {
            int n = 2;
            List<String> commands = LeetCodeUtils.list("RIGHT", "DOWN");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.finalPositionOfSnake(n, commands)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 3, commands = [\"DOWN\",\"RIGHT\",\"UP\"]");
        try {
            int n = 3;
            List<String> commands = LeetCodeUtils.list("DOWN", "RIGHT", "UP");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.finalPositionOfSnake(n, commands)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
