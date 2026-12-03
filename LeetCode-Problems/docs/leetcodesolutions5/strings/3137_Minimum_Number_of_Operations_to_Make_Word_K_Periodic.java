import util.*;

class Solution3137_Minimum_Number_of_Operations_to_Make_Word_K_Periodic {
    public int minimumOperationsToMakeKPeriodic(String word, int k) {
        Map<String, Integer> cnt = new HashMap<>();
        int n = word.length();
        int mx = 0;
        for (int i = 0; i < n; i += k) {
            mx = Math.max(mx, cnt.merge(word.substring(i, i + k), 1, Integer::sum));
        }
        return n / k - mx;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3137_Minimum_Number_of_Operations_to_Make_Word_K_Periodic _tcSol = new Solution3137_Minimum_Number_of_Operations_to_Make_Word_K_Periodic();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"leetcodeleet\", k = 4");
        try {
            String word = "leetcodeleet";
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperationsToMakeKPeriodic(word, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"leetcoleet\", k = 2");
        try {
            String word = "leetcoleet";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperationsToMakeKPeriodic(word, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}