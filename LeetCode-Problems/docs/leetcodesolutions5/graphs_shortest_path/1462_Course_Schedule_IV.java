import util.*;

class Solution1462_Course_Schedule_IV {
    public List<Boolean> checkIfPrerequisite(int n, int[][] prerequisites, int[][] queries) {
        boolean[][] f = new boolean[n][n];
        for (var p : prerequisites) {
            f[p[0]][p[1]] = true;
        }
        for (int k = 0; k < n; ++k) {
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    f[i][j] |= f[i][k] && f[k][j];
                }
            }
        }
        List<Boolean> ans = new ArrayList<>();
        for (var q : queries) {
            ans.add(f[q[0]][q[1]]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1462_Course_Schedule_IV _tcSol = new Solution1462_Course_Schedule_IV();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "numCourses = 2, prerequisites = [[1,0]], queries = [[0,1],[1,0]]");
        try {
            int n = 2;
            int[][] prerequisites = new int[][]{new int[]{1, 0}};
            int[][] queries = new int[][]{new int[]{0, 1}, new int[]{1, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkIfPrerequisite(n, prerequisites, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[false,true]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "numCourses = 2, prerequisites = [], queries = [[1,0],[0,1]]");
        try {
            int n = 2;
            int[][] prerequisites = new int[][]{};
            int[][] queries = new int[][]{new int[]{1, 0}, new int[]{0, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkIfPrerequisite(n, prerequisites, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[false,false]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "numCourses = 3, prerequisites = [[1,2],[1,0],[2,0]], queries = [[1,0],[1,2]]");
        try {
            int n = 3;
            int[][] prerequisites = new int[][]{new int[]{1, 2}, new int[]{1, 0}, new int[]{2, 0}};
            int[][] queries = new int[][]{new int[]{1, 0}, new int[]{1, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkIfPrerequisite(n, prerequisites, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[true,true]");
        System.out.println();
    }
}