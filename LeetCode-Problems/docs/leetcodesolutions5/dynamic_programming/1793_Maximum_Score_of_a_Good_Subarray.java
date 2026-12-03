import util.*;

class Solution1793_Maximum_Score_of_a_Good_Subarray {
    public int maximumScore(int[] nums, int k) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            int v = nums[i];
            while (!stk.isEmpty() && nums[stk.peek()] >= v) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            int v = nums[i];
            while (!stk.isEmpty() && nums[stk.peek()] > v) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (left[i] + 1 <= k && k <= right[i] - 1) {
                ans = Math.max(ans, nums[i] * (right[i] - left[i] - 1));
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1793_Maximum_Score_of_a_Good_Subarray _tcSol = new Solution1793_Maximum_Score_of_a_Good_Subarray();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,4,3,7,4,5], k = 3");
        try {
            int[] nums = new int[]{1, 4, 3, 7, 4, 5};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumScore(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,5,4,5,4,1,1,1], k = 0");
        try {
            int[] nums = new int[]{5, 5, 4, 5, 4, 1, 1, 1};
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumScore(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();
    }
}