import util.*;

class Solution3286_Find_a_Safe_Walk_Through_a_Grid {
    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();
        int[][] dist = new int[m][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = grid.get(0).get(0);
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {0, 0});
        final int[] dirs = {-1, 0, 1, 0, -1};
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int x = curr[0], y = curr[1];
            for (int i = 0; i < 4; i++) {
                int nx = x + dirs[i];
                int ny = y + dirs[i + 1];
                if (nx >= 0 && nx < m && ny >= 0 && ny < n
                    && dist[nx][ny] > dist[x][y] + grid.get(nx).get(ny)) {
                    dist[nx][ny] = dist[x][y] + grid.get(nx).get(ny);
                    q.offer(new int[] {nx, ny});
                }
            }
        }
        return dist[m - 1][n - 1] < health;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3286_Find_a_Safe_Walk_Through_a_Grid _tcSol = new Solution3286_Find_a_Safe_Walk_Through_a_Grid();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]], health = 1");
        try {
            List<List<Integer>> grid = LeetCodeUtils.list(LeetCodeUtils.list(0, 1, 0, 0, 0), LeetCodeUtils.list(0, 1, 0, 1, 0), LeetCodeUtils.list(0, 0, 0, 1, 0));
            int health = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSafeWalk(grid, health)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[0,1,1,0,0,0],[1,0,1,0,0,0],[0,1,1,1,0,1],[0,0,1,0,1,0]], health = 3");
        try {
            List<List<Integer>> grid = LeetCodeUtils.list(LeetCodeUtils.list(0, 1, 1, 0, 0, 0), LeetCodeUtils.list(1, 0, 1, 0, 0, 0), LeetCodeUtils.list(0, 1, 1, 1, 0, 1), LeetCodeUtils.list(0, 0, 1, 0, 1, 0));
            int health = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSafeWalk(grid, health)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "grid = [[1,1,1],[1,0,1],[1,1,1]], health = 5");
        try {
            List<List<Integer>> grid = LeetCodeUtils.list(LeetCodeUtils.list(1, 1, 1), LeetCodeUtils.list(1, 0, 1), LeetCodeUtils.list(1, 1, 1));
            int health = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSafeWalk(grid, health)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}
