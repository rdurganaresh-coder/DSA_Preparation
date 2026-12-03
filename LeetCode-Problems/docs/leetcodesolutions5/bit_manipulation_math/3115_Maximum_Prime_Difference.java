import util.*;

class Solution3115_Maximum_Prime_Difference {
    public int maximumPrimeDifference(int[] nums) {
        for (int i = 0;; ++i) {
            if (isPrime(nums[i])) {
                for (int j = nums.length - 1;; --j) {
                    if (isPrime(nums[j])) {
                        return j - i;
                    }
                }
            }
        }
    }

    private boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int v = 2; v * v <= x; ++v) {
            if (x % v == 0) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3115_Maximum_Prime_Difference _tcSol = new Solution3115_Maximum_Prime_Difference();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,2,9,5,3]");
        try {
            int[] nums = new int[]{4, 2, 9, 5, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumPrimeDifference(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,8,2,8]");
        try {
            int[] nums = new int[]{4, 8, 2, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumPrimeDifference(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}