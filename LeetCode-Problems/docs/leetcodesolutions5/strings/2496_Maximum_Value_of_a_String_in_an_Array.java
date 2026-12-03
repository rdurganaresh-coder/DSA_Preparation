import util.*;

class Solution2496_Maximum_Value_of_a_String_in_an_Array {
    public int maximumValue(String[] strs) {
        int ans = 0;
        for (var s : strs) {
            ans = Math.max(ans, f(s));
        }
        return ans;
    }

    private int f(String s) {
        int x = 0;
        for (int i = 0, n = s.length(); i < n; ++i) {
            char c = s.charAt(i);
            if (Character.isLetter(c)) {
                return n;
            }
            x = x * 10 + (c - '0');
        }
        return x;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2496_Maximum_Value_of_a_String_in_an_Array _tcSol = new Solution2496_Maximum_Value_of_a_String_in_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "strs = [\"alic3\",\"bob\",\"3\",\"4\",\"00000\"]");
        try {
            String[] strs = new String[]{"alic3", "bob", "3", "4", "00000"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumValue(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "strs = [\"1\",\"01\",\"001\",\"0001\"]");
        try {
            String[] strs = new String[]{"1", "01", "001", "0001"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumValue(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}