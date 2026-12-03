import util.*;

class Solution2370_Longest_Ideal_Subsequence {
    public int longestIdealString(String s, int k) {
        int n = s.length();
        int ans = 1;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        Map<Character, Integer> d = new HashMap<>(26);
        d.put(s.charAt(0), 0);
        for (int i = 1; i < n; ++i) {
            char a = s.charAt(i);
            for (char b = 'a'; b <= 'z'; ++b) {
                if (Math.abs(a - b) > k) {
                    continue;
                }
                if (d.containsKey(b)) {
                    dp[i] = Math.max(dp[i], dp[d.get(b)] + 1);
                }
            }
            d.put(a, i);
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2370_Longest_Ideal_Subsequence _tcSol = new Solution2370_Longest_Ideal_Subsequence();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"acfgbd\", k = 2");
        try {
            String s = "acfgbd";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestIdealString(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcd\", k = 3");
        try {
            String s = "abcd";
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestIdealString(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}