import util.*;

class Solution3221_Maximum_Array_Hopping_Score_II {
    public long maxScore(int[] nums) {
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < nums.length; ++i) {
            while (!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                stk.pop();
            }
            stk.push(i);
        }
        long ans = 0, i = 0;
        while (!stk.isEmpty()) {
            int j = stk.pollLast();
            ans += (j - i) * nums[j];
            i = j;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3221_Maximum_Array_Hopping_Score_II _tcSol = new Solution3221_Maximum_Array_Hopping_Score_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,5,8]");
        try {
            int[] nums = new int[]{1, 5, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "16");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,5,2,8,9,1,3]");
        try {
            int[] nums = new int[]{4, 5, 2, 8, 9, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "42");
        System.out.println();
    }
}