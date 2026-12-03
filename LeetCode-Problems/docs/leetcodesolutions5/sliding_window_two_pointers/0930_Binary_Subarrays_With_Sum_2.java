import util.*;

class Solution0930_Binary_Subarrays_With_Sum_2 {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int i1 = 0, i2 = 0, s1 = 0, s2 = 0, j = 0, ans = 0;
        int n = nums.length;
        while (j < n) {
            s1 += nums[j];
            s2 += nums[j];
            while (i1 <= j && s1 > goal) {
                s1 -= nums[i1++];
            }
            while (i2 <= j && s2 >= goal) {
                s2 -= nums[i2++];
            }
            ans += i2 - i1;
            ++j;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0930_Binary_Subarrays_With_Sum_2 _tcSol = new Solution0930_Binary_Subarrays_With_Sum_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,0,1,0,1], goal = 2");
        try {
            int[] nums = new int[]{1, 0, 1, 0, 1};
            int goal = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSubarraysWithSum(nums, goal)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,0,0,0,0], goal = 0");
        try {
            int[] nums = new int[]{0, 0, 0, 0, 0};
            int goal = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSubarraysWithSum(nums, goal)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();
    }
}