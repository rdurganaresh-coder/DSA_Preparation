import util.*;

class NeighborSum3242 {
    private int[][] grid;
    private final Map<Integer, int[]> d = new HashMap<>();
    private final int[][] dirs = {{-1, 0, 1, 0, -1}, {-1, 1, 1, -1, -1}};

    public NeighborSum3242(int[][] grid) {
        this.grid = grid;
        int m = grid.length, n = grid[0].length;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                d.put(grid[i][j], new int[] {i, j});
            }
        }
    }

    public int adjacentSum(int value) {
        return cal(value, 0);
    }

    public int diagonalSum(int value) {
        return cal(value, 1);
    }

    private int cal(int value, int k) {
        int[] p = d.get(value);
        int s = 0;
        for (int q = 0; q < 4; ++q) {
            int x = p[0] + dirs[k][q], y = p[1] + dirs[k][q + 1];
            if (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length) {
                s += grid[x][y];
            }
        }
        return s;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"NeighborSum\", \"adjacentSum\", \"adjacentSum\", \"diagonalSum\", \"diagonalSum\"] [[[[0, 1, 2], [3, 4, 5], [6, 7, 8]]], [1], [4], [4], [8]]");
        try {
            NeighborSum3242 _o = new NeighborSum3242(new int[][]{new int[]{0, 1, 2}, new int[]{3, 4, 5}, new int[]{6, 7, 8}});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.adjacentSum(1)));
            _r.add(LeetCodeUtils.show(_o.adjacentSum(4)));
            _r.add(LeetCodeUtils.show(_o.diagonalSum(4)));
            _r.add(LeetCodeUtils.show(_o.diagonalSum(8)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 6, 16, 16, 4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"NeighborSum\", \"adjacentSum\", \"diagonalSum\"] [[[[1, 2, 0, 3], [4, 7, 15, 6], [8, 9, 10, 11], [12, 13, 14, 5]]], [15], [9]]");
        try {
            NeighborSum3242 _o = new NeighborSum3242(new int[][]{new int[]{1, 2, 0, 3}, new int[]{4, 7, 15, 6}, new int[]{8, 9, 10, 11}, new int[]{12, 13, 14, 5}});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.adjacentSum(15)));
            _r.add(LeetCodeUtils.show(_o.diagonalSum(9)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 23, 45]");
        System.out.println();
    }
}

/**
 * Your NeighborSum3242 object will be instantiated and called as such:
 * NeighborSum3242 obj = new NeighborSum3242(grid);
 * int param_1 = obj.adjacentSum(value);
 * int param_2 = obj.diagonalSum(value);
 */
