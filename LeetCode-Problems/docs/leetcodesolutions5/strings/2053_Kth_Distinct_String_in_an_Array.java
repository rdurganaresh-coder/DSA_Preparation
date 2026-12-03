import util.*;

class Solution2053_Kth_Distinct_String_in_an_Array {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> cnt = new HashMap<>();
        for (String s : arr) {
            cnt.merge(s, 1, Integer::sum);
        }
        for (String s : arr) {
            if (cnt.get(s) == 1 && --k == 0) {
                return s;
            }
        }
        return "";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2053_Kth_Distinct_String_in_an_Array _tcSol = new Solution2053_Kth_Distinct_String_in_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [\"d\",\"b\",\"c\",\"b\",\"c\",\"a\"], k = 2");
        try {
            String[] arr = new String[]{"d", "b", "c", "b", "c", "a"};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthDistinct(arr, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"a\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [\"aaa\",\"aa\",\"a\"], k = 1");
        try {
            String[] arr = new String[]{"aaa", "aa", "a"};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthDistinct(arr, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"aaa\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "arr = [\"a\",\"b\",\"a\"], k = 3");
        try {
            String[] arr = new String[]{"a", "b", "a"};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthDistinct(arr, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"\"");
        System.out.println();
    }
}
