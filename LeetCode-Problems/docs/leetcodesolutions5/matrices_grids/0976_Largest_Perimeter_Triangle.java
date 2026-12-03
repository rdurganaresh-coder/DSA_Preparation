import util.*;

class Solution0976_Largest_Perimeter_Triangle {
    public int largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        for (int i = nums.length - 1; i >= 2; --i) {
            int c = nums[i - 1] + nums[i - 2];
            if (c > nums[i]) {
                return c + nums[i];
            }
        }
        return 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0976_Largest_Perimeter_Triangle _tcSol = new Solution0976_Largest_Perimeter_Triangle();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,1,2]");
        try {
            int[] nums = new int[]{2, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestPerimeter(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,1,10]");
        try {
            int[] nums = new int[]{1, 2, 1, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestPerimeter(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}