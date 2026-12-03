import util.*;

class Solution2864_Maximum_Odd_Binary_Number {
    public String maximumOddBinaryNumber(String s) {
        int cnt = s.length() - s.replace("1", "").length();
        return "1".repeat(cnt - 1) + "0".repeat(s.length() - cnt) + "1";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2864_Maximum_Odd_Binary_Number _tcSol = new Solution2864_Maximum_Odd_Binary_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"010\"");
        try {
            String s = "010";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumOddBinaryNumber(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"001\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"0101\"");
        try {
            String s = "0101";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumOddBinaryNumber(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"1001\"");
        System.out.println();
    }
}