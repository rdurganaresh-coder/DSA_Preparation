import util.*;

class Solution2470_Number_of_Subarrays_With_LCM_Equal_to_K {
    public int subarrayLCM(int[] nums, int k) {
        int ans = 0;
        for (int i = 0; i < nums.length; ++i) {
            int a = 1;
            for (int j = i; j < nums.length; ++j) {
                if (k % nums[j] != 0) {
                    break;
                }
                a = lcm(a, nums[j]);
                if (a == k) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    private int lcm(int a, int b) {
        return a / gcd(a, b) * b;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2470_Number_of_Subarrays_With_LCM_Equal_to_K _tcSol = new Solution2470_Number_of_Subarrays_With_LCM_Equal_to_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,6,2,7,1], k = 6");
        try {
            int[] nums = new int[]{3, 6, 2, 7, 1};
            int k = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarrayLCM(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3], k = 2");
        try {
            int[] nums = new int[]{3};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarrayLCM(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
