import util.*;

class Solution0084_Largest_Rectangle_in_Histogram {
    public int largestRectangleArea(int[] heights) {
        int res = 0, n = heights.length;
        Deque<Integer> stk = new ArrayDeque<>();
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(right, n);
        for (int i = 0; i < n; ++i) {
            while (!stk.isEmpty() && heights[stk.peek()] >= heights[i]) {
                right[stk.pop()] = i;
            }
            left[i] = stk.isEmpty() ? -1 : stk.peek();
            stk.push(i);
        }
        for (int i = 0; i < n; ++i) {
            res = Math.max(res, heights[i] * (right[i] - left[i] - 1));
        }
        return res;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0084_Largest_Rectangle_in_Histogram _tcSol = new Solution0084_Largest_Rectangle_in_Histogram();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "heights = [2,1,5,6,2,3]");
        try {
            int[] heights = new int[]{2, 1, 5, 6, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestRectangleArea(heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "heights = [2,4]");
        try {
            int[] heights = new int[]{2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestRectangleArea(heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}