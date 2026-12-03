import util.*;

class Solution3029_Minimum_Time_to_Revert_Word_to_Initial_State_I {
    public int minimumTimeToInitialState(String word, int k) {
        int n = word.length();
        for (int i = k; i < n; i += k) {
            if (word.substring(i).equals(word.substring(0, n - i))) {
                return i / k;
            }
        }
        return (n + k - 1) / k;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3029_Minimum_Time_to_Revert_Word_to_Initial_State_I _tcSol = new Solution3029_Minimum_Time_to_Revert_Word_to_Initial_State_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"abacaba\", k = 3");
        try {
            String word = "abacaba";
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumTimeToInitialState(word, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"abacaba\", k = 4");
        try {
            String word = "abacaba";
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumTimeToInitialState(word, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word = \"abcbabcd\", k = 2");
        try {
            String word = "abcbabcd";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumTimeToInitialState(word, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}