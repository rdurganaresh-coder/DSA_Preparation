import util.*;

class Solution1403_Minimum_Subsequence_in_Non_Increasing_Order {
    public List<Integer> minSubsequence(int[] nums) {
        Arrays.sort(nums);
        List<Integer> ans = new ArrayList<>();
        int s = Arrays.stream(nums).sum();
        int t = 0;
        for (int i = nums.length - 1; i >= 0; i--) {
            t += nums[i];
            ans.add(nums[i]);
            if (t > s - t) {
                break;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1403_Minimum_Subsequence_in_Non_Increasing_Order _tcSol = new Solution1403_Minimum_Subsequence_in_Non_Increasing_Order();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,3,10,9,8]");
        try {
            int[] nums = new int[]{4, 3, 10, 9, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSubsequence(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[10,9]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,4,7,6,7]");
        try {
            int[] nums = new int[]{4, 4, 7, 6, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSubsequence(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,7,6]");
        System.out.println();
    }
}