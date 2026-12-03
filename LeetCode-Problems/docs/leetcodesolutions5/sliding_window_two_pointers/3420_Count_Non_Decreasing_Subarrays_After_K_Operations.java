import util.*;

class Solution3420_Count_Non_Decreasing_Subarrays_After_K_Operations {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> q = new ArrayDeque<>();
        long ans = 0;
        long cost = 0;
        int r = n - 1;
        for (int l = n - 1; l >= 0; --l) {
            int x = nums[l];
            while (!q.isEmpty() && nums[q.peekLast()] <= x) {
                int s = q.pollLast();
                int end = q.isEmpty() ? r + 1 : q.peekLast();
                cost += (long) (end - s) * (x - nums[s]);
            }
            q.offerLast(l);
            while (cost > k) {
                cost -= nums[q.peekFirst()] - nums[r];
                if (q.peekFirst() == r) {
                    q.pollFirst();
                }
                --r;
            }
            ans += r - l + 1;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3420_Count_Non_Decreasing_Subarrays_After_K_Operations _tcSol = new Solution3420_Count_Non_Decreasing_Subarrays_After_K_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [6,3,1,2,4,4], k = 7");
        try {
            int[] nums = new int[]{6, 3, 1, 2, 4, 4};
            int k = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countNonDecreasingSubarrays(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "17");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [6,3,1,3,6], k = 4");
        try {
            int[] nums = new int[]{6, 3, 1, 3, 6};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countNonDecreasingSubarrays(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}
