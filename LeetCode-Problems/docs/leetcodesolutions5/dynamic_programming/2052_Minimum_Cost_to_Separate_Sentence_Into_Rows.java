import util.*;

class Solution2052_Minimum_Cost_to_Separate_Sentence_Into_Rows {
    private Integer[] f;
    private int[] s;
    private int k;
    private int n;

    public int minimumCost(String sentence, int k) {
        this.k = k;
        String[] words = sentence.split(" ");
        n = words.length;
        f = new Integer[n];
        s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + words[i].length();
        }
        return dfs(0);
    }

    private int dfs(int i) {
        if (s[n] - s[i] + n - i - 1 <= k) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        int ans = Integer.MAX_VALUE;
        for (int j = i + 1; j < n && s[j] - s[i] + j - i - 1 <= k; ++j) {
            int m = s[j] - s[i] + j - i - 1;
            ans = Math.min(ans, dfs(j) + (k - m) * (k - m));
        }
        return f[i] = ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2052_Minimum_Cost_to_Separate_Sentence_Into_Rows _tcSol = new Solution2052_Minimum_Cost_to_Separate_Sentence_Into_Rows();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "sentence = \"i love leetcode\", k = 12");
        try {
            String sentence = "i love leetcode";
            int k = 12;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumCost(sentence, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "36");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "sentence = \"a\", k = 5");
        try {
            String sentence = "a";
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumCost(sentence, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
