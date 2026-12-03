import util.*;

class Solution0001_Two_Sum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> d = new HashMap<>();
        for (int i = 0;; ++i) {
            int x = nums[i];
            int y = target - x;
            if (d.containsKey(y)) {
                return new int[] {d.get(y), i};
            }
            d.put(x, i);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0001_Two_Sum _tcSol = new Solution0001_Two_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,7,11,15], target = 9");
        try {
            int[] nums = new int[]{2, 7, 11, 15};
            int target = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.twoSum(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,2,4], target = 6");
        try {
            int[] nums = new int[]{3, 2, 4};
            int target = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.twoSum(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [3,3], target = 6");
        try {
            int[] nums = new int[]{3, 3};
            int target = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.twoSum(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1]");
        System.out.println();
    }
}
