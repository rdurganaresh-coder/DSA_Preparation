import util.*;

class Solution0907_Sum_of_Subarray_Minimums {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            while (!stk.isEmpty() && arr[stk.peek()] >= arr[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.isEmpty() && arr[stk.peek()] > arr[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        final int mod = (int) 1e9 + 7;
        long ans = 0;
        for (int i = 0; i < n; ++i) {
            ans += (long) (i - left[i]) * (right[i] - i) % mod * arr[i] % mod;
            ans %= mod;
        }
        return (int) ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0907_Sum_of_Subarray_Minimums _tcSol = new Solution0907_Sum_of_Subarray_Minimums();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [3,1,2,4]");
        try {
            int[] arr = new int[]{3, 1, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumSubarrayMins(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "17");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [11,81,94,43,3]");
        try {
            int[] arr = new int[]{11, 81, 94, 43, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumSubarrayMins(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "444");
        System.out.println();
    }
}