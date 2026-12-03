import util.*;

class Solution3014_Minimum_Number_of_Pushes_to_Type_Word_I {
    public int minimumPushes(String word) {
        int n = word.length();
        int ans = 0, k = 1;
        for (int i = 0; i < n / 8; ++i) {
            ans += k * 8;
            ++k;
        }
        ans += k * (n % 8);
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3014_Minimum_Number_of_Pushes_to_Type_Word_I _tcSol = new Solution3014_Minimum_Number_of_Pushes_to_Type_Word_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"abcde\"");
        try {
            String word = "abcde";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPushes(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"xycdefghij\"");
        try {
            String word = "xycdefghij";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPushes(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}