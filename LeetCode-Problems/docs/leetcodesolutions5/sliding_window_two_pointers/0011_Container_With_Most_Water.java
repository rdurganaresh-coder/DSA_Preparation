import util.*;

class Solution0011_Container_With_Most_Water {
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1;
        int ans = 0;
        while (l < r) {
            int t = Math.min(height[l], height[r]) * (r - l);
            ans = Math.max(ans, t);
            if (height[l] < height[r]) {
                ++l;
            } else {
                --r;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0011_Container_With_Most_Water _tcSol = new Solution0011_Container_With_Most_Water();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "height = [1,8,6,2,5,4,8,3,7]");
        try {
            int[] height = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxArea(height)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "49");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "height = [1,1]");
        try {
            int[] height = new int[]{1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxArea(height)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
