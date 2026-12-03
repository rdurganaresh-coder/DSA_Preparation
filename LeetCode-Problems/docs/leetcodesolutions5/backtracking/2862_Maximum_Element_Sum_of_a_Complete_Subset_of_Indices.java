import util.*;

class Solution2862_Maximum_Element_Sum_of_a_Complete_Subset_of_Indices {
    public long maximumSum(List<Integer> nums) {
        long ans = 0;
        int n = nums.size();
        for (int k = 1; k <= n; ++k) {
            long t = 0;
            for (int j = 1; k * j * j <= n; ++j) {
                t += nums.get(k * j * j - 1);
            }
            ans = Math.max(ans, t);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2862_Maximum_Element_Sum_of_a_Complete_Subset_of_Indices _tcSol = new Solution2862_Maximum_Element_Sum_of_a_Complete_Subset_of_Indices();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [8,7,3,5,7,2,4,9]");
        try {
            List<Integer> nums = LeetCodeUtils.list(8, 7, 3, 5, 7, 2, 4, 9);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "16");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [8,10,3,8,1,13,7,9,4]");
        try {
            List<Integer> nums = LeetCodeUtils.list(8, 10, 3, 8, 1, 13, 7, 9, 4);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();
    }
}
