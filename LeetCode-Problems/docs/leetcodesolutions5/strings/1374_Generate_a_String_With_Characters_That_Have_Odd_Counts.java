import util.*;

class Solution1374_Generate_a_String_With_Characters_That_Have_Odd_Counts {
    public String generateTheString(int n) {
        return (n % 2 == 1) ? "a".repeat(n) : "a".repeat(n - 1) + "b";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1374_Generate_a_String_With_Characters_That_Have_Odd_Counts _tcSol = new Solution1374_Generate_a_String_With_Characters_That_Have_Odd_Counts();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 4");
        try {
            int n = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.generateTheString(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"pppz\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 2");
        try {
            int n = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.generateTheString(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"xy\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 7");
        try {
            int n = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.generateTheString(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"holasss\"");
        System.out.println();
    }
}