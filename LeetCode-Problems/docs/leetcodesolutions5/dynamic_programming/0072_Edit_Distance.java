import util.*;

class Solution0072_Edit_Distance {
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] f = new int[m + 1][n + 1];
        for (int j = 1; j <= n; ++j) {
            f[0][j] = j;
        }
        for (int i = 1; i <= m; ++i) {
            f[i][0] = i;
            for (int j = 1; j <= n; ++j) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    f[i][j] = f[i - 1][j - 1];
                } else {
                    f[i][j] = Math.min(f[i - 1][j], Math.min(f[i][j - 1], f[i - 1][j - 1])) + 1;
                }
            }
        }
        return f[m][n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0072_Edit_Distance _tcSol = new Solution0072_Edit_Distance();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word1 = \"horse\", word2 = \"ros\"");
        try {
            String word1 = "horse";
            String word2 = "ros";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDistance(word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word1 = \"intention\", word2 = \"execution\"");
        try {
            String word1 = "intention";
            String word2 = "execution";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDistance(word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}