import util.*;

class Solution1461_Check_If_a_String_Contains_All_Binary_Codes_of_Size_K {
    public boolean hasAllCodes(String s, int k) {
        int n = s.length();
        int m = 1 << k;
        if (n - k + 1 < m) {
            return false;
        }
        Set<String> ss = new HashSet<>();
        for (int i = 0; i < n - k + 1; ++i) {
            ss.add(s.substring(i, i + k));
        }
        return ss.size() == m;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1461_Check_If_a_String_Contains_All_Binary_Codes_of_Size_K _tcSol = new Solution1461_Check_If_a_String_Contains_All_Binary_Codes_of_Size_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"00110110\", k = 2");
        try {
            String s = "00110110";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasAllCodes(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"0110\", k = 1");
        try {
            String s = "0110";
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasAllCodes(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"0110\", k = 2");
        try {
            String s = "0110";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasAllCodes(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
