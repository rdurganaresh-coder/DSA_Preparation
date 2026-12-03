import util.*;

class Solution2943_Maximize_Area_of_Square_Hole_in_Grid {
    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        int x = Math.min(f(hBars), f(vBars));
        return x * x;
    }

    private int f(int[] nums) {
        Arrays.sort(nums);
        int ans = 1, cnt = 1;
        for (int i = 1; i < nums.length; ++i) {
            if (nums[i] == nums[i - 1] + 1) {
                ans = Math.max(ans, ++cnt);
            } else {
                cnt = 1;
            }
        }
        return ans + 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2943_Maximize_Area_of_Square_Hole_in_Grid _tcSol = new Solution2943_Maximize_Area_of_Square_Hole_in_Grid();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 2, m = 1, hBars = [2,3], vBars = [2]");
        try {
            int n = 2;
            int m = 1;
            int[] hBars = new int[]{2, 3};
            int[] vBars = new int[]{2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximizeSquareHoleArea(n, m, hBars, vBars)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 1, m = 1, hBars = [2], vBars = [2]");
        try {
            int n = 1;
            int m = 1;
            int[] hBars = new int[]{2};
            int[] vBars = new int[]{2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximizeSquareHoleArea(n, m, hBars, vBars)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 2, m = 3, hBars = [2,3], vBars = [2,4]");
        try {
            int n = 2;
            int m = 3;
            int[] hBars = new int[]{2, 3};
            int[] vBars = new int[]{2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximizeSquareHoleArea(n, m, hBars, vBars)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}