import util.*;

class Solution2913_Subarrays_Distinct_Element_Sum_of_Squares_I {
    public int sumCounts(List<Integer> nums) {
        int ans = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            int[] s = new int[101];
            int cnt = 0;
            for (int j = i; j < n; ++j) {
                if (++s[nums.get(j)] == 1) {
                    ++cnt;
                }
                ans += cnt * cnt;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2913_Subarrays_Distinct_Element_Sum_of_Squares_I _tcSol = new Solution2913_Subarrays_Distinct_Element_Sum_of_Squares_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,1]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 1);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumCounts(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 1);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumCounts(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}