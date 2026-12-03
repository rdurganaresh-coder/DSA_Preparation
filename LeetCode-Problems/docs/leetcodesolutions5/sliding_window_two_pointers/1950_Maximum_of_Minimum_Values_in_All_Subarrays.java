import util.*;

class Solution1950_Maximum_of_Minimum_Values_in_All_Subarrays {
    public int[] findMaximums(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            int m = right[i] - left[i] - 1;
            ans[m - 1] = Math.max(ans[m - 1], nums[i]);
        }
        for (int i = n - 2; i >= 0; --i) {
            ans[i] = Math.max(ans[i], ans[i + 1]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1950_Maximum_of_Minimum_Values_in_All_Subarrays _tcSol = new Solution1950_Maximum_of_Minimum_Values_in_All_Subarrays();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,2,4]");
        try {
            int[] nums = new int[]{0, 1, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaximums(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,2,1,0]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [10,20,50,10]");
        try {
            int[] nums = new int[]{10, 20, 50, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaximums(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[50,20,10,10]");
        System.out.println();
    }
}