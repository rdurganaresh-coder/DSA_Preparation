import util.*;

class Solution1812_Determine_Color_of_a_Chessboard_Square {
    public boolean squareIsWhite(String coordinates) {
        return (coordinates.charAt(0) + coordinates.charAt(1)) % 2 == 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1812_Determine_Color_of_a_Chessboard_Square _tcSol = new Solution1812_Determine_Color_of_a_Chessboard_Square();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "coordinates = \"a1\"");
        try {
            String coordinates = "a1";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.squareIsWhite(coordinates)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "coordinates = \"h3\"");
        try {
            String coordinates = "h3";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.squareIsWhite(coordinates)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "coordinates = \"c7\"");
        try {
            String coordinates = "c7";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.squareIsWhite(coordinates)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}