import util.*;

class Solution2914_Minimum_Number_of_Changes_to_Make_Binary_String_Beautiful {
    public int minChanges(String s) {
        int ans = 0;
        for (int i = 1; i < s.length(); i += 2) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2914_Minimum_Number_of_Changes_to_Make_Binary_String_Beautiful _tcSol = new Solution2914_Minimum_Number_of_Changes_to_Make_Binary_String_Beautiful();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1001\"");
        try {
            String s = "1001";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minChanges(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"10\"");
        try {
            String s = "10";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minChanges(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"0000\"");
        try {
            String s = "0000";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minChanges(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}