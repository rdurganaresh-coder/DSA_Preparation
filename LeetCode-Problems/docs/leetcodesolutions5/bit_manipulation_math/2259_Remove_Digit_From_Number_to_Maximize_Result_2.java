import util.*;

class Solution2259_Remove_Digit_From_Number_to_Maximize_Result_2 {
    public String removeDigit(String number, char digit) {
        int last = -1;
        int n = number.length();
        for (int i = 0; i < n; ++i) {
            char d = number.charAt(i);
            if (d == digit) {
                last = i;
                if (i + 1 < n && d < number.charAt(i + 1)) {
                    break;
                }
            }
        }
        return number.substring(0, last) + number.substring(last + 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2259_Remove_Digit_From_Number_to_Maximize_Result_2 _tcSol = new Solution2259_Remove_Digit_From_Number_to_Maximize_Result_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "number = \"123\", digit = \"3\"");
        try {
            String number = "123";
            char digit = '3';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeDigit(number, digit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"12\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "number = \"1231\", digit = \"1\"");
        try {
            String number = "1231";
            char digit = '1';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeDigit(number, digit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"231\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "number = \"551\", digit = \"5\"");
        try {
            String number = "551";
            char digit = '5';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeDigit(number, digit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"51\"");
        System.out.println();
    }
}