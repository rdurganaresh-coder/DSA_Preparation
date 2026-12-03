import util.*;

class Solution2218_Maximum_Value_of_K_Coins_From_Piles_2 {
    public int maxValueOfCoins(List<List<Integer>> piles, int k) {
        int[] f = new int[k + 1];
        for (var nums : piles) {
            int[] s = new int[nums.size() + 1];
            for (int j = 1; j <= nums.size(); ++j) {
                s[j] = s[j - 1] + nums.get(j - 1);
            }
            for (int j = k; j >= 0; --j) {
                for (int h = 0; h < s.length && h <= j; ++h) {
                    f[j] = Math.max(f[j], f[j - h] + s[h]);
                }
            }
        }
        return f[k];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2218_Maximum_Value_of_K_Coins_From_Piles_2 _tcSol = new Solution2218_Maximum_Value_of_K_Coins_From_Piles_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "piles = [[1,100,3],[7,8,9]], k = 2");
        try {
            List<List<Integer>> piles = LeetCodeUtils.list(LeetCodeUtils.list(1, 100, 3), LeetCodeUtils.list(7, 8, 9));
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxValueOfCoins(piles, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "101");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "piles = [[100],[100],[100],[100],[100],[100],[1,1,1,1,1,1,700]], k = 7");
        try {
            List<List<Integer>> piles = LeetCodeUtils.list(LeetCodeUtils.list(100), LeetCodeUtils.list(100), LeetCodeUtils.list(100), LeetCodeUtils.list(100), LeetCodeUtils.list(100), LeetCodeUtils.list(100), LeetCodeUtils.list(1, 1, 1, 1, 1, 1, 700));
            int k = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxValueOfCoins(piles, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "706");
        System.out.println();
    }
}
