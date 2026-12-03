import util.*;

class Solution2283_Check_if_Number_Has_Equal_Digit_Count_and_Digit_Value {
    public boolean digitCount(String num) {
        int[] cnt = new int[10];
        int n = num.length();
        for (int i = 0; i < n; ++i) {
            ++cnt[num.charAt(i) - '0'];
        }
        for (int i = 0; i < n; ++i) {
            if (num.charAt(i) - '0' != cnt[i]) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2283_Check_if_Number_Has_Equal_Digit_Count_and_Digit_Value _tcSol = new Solution2283_Check_if_Number_Has_Equal_Digit_Count_and_Digit_Value();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = \"1210\"");
        try {
            String num = "1210";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.digitCount(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = \"030\"");
        try {
            String num = "030";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.digitCount(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}