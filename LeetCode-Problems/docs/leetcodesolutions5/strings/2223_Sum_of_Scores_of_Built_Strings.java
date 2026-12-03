import util.*;

class Solution2223_Sum_of_Scores_of_Built_Strings {
    public long sumScores(String s) {
        int n = s.length();
        int[] z = new int[n];
        for (int i = 1, l = 0, r = 0; i < n; ++i) {
            if (i <= r) {
                z[i] = Math.min(r - i + 1, z[i - l]);
            }
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
                ++z[i];
            }
            if (i + z[i] - 1 > r) {
                l = i;
                r = i + z[i] - 1;
            }
        }
        long ans = n;
        for (int x : z) {
            ans += x;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2223_Sum_of_Scores_of_Built_Strings _tcSol = new Solution2223_Sum_of_Scores_of_Built_Strings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"babab\"");
        try {
            String s = "babab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumScores(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"azbazbzaz\"");
        try {
            String s = "azbazbzaz";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumScores(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "14");
        System.out.println();
    }
}
