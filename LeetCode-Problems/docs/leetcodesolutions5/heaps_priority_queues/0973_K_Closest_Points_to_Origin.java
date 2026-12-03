import util.*;

class Solution0973_K_Closest_Points_to_Origin {
    public int[][] kClosest(int[][] points, int k) {
        Arrays.sort(
            points, (p1, p2) -> Double.compare(Math.hypot(p1[0], p1[1]), Math.hypot(p2[0], p2[1])));
        return Arrays.copyOfRange(points, 0, k);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0973_K_Closest_Points_to_Origin _tcSol = new Solution0973_K_Closest_Points_to_Origin();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "points = [[1,3],[-2,2]], k = 1");
        try {
            int[][] points = new int[][]{new int[]{1, 3}, new int[]{-2, 2}};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kClosest(points, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[-2,2]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "points = [[3,3],[5,-1],[-2,4]], k = 2");
        try {
            int[][] points = new int[][]{new int[]{3, 3}, new int[]{5, -1}, new int[]{-2, 4}};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kClosest(points, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[3,3],[-2,4]]");
        System.out.println();
    }
}
