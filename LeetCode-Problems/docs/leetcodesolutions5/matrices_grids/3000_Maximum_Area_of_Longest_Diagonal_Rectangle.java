import util.*;

class Solution3000_Maximum_Area_of_Longest_Diagonal_Rectangle {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        int ans = 0, mx = 0;
        for (var d : dimensions) {
            int l = d[0], w = d[1];
            int t = l * l + w * w;
            if (mx < t) {
                mx = t;
                ans = l * w;
            } else if (mx == t) {
                ans = Math.max(ans, l * w);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3000_Maximum_Area_of_Longest_Diagonal_Rectangle _tcSol = new Solution3000_Maximum_Area_of_Longest_Diagonal_Rectangle();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "dimensions = [[9,3],[8,6]]");
        try {
            int[][] dimensions = new int[][]{new int[]{9, 3}, new int[]{8, 6}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.areaOfMaxDiagonal(dimensions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "48");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "dimensions = [[3,4],[4,3]]");
        try {
            int[][] dimensions = new int[][]{new int[]{3, 4}, new int[]{4, 3}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.areaOfMaxDiagonal(dimensions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}