import util.*;

class Solution2447_Number_of_Subarrays_With_GCD_Equal_to_K {
    public int subarrayGCD(int[] nums, int k) {
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int g = 0;
            for (int j = i; j < n; ++j) {
                g = gcd(g, nums[j]);
                if (g == k) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2447_Number_of_Subarrays_With_GCD_Equal_to_K _tcSol = new Solution2447_Number_of_Subarrays_With_GCD_Equal_to_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [9,3,1,2,6,3], k = 3");
        try {
            int[] nums = new int[]{9, 3, 1, 2, 6, 3};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarrayGCD(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4], k = 7");
        try {
            int[] nums = new int[]{4};
            int k = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarrayGCD(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}