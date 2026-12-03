import util.*;

class Solution1301_Number_of_Paths_with_Max_Score {
    private List<String> board;
    private int n;
    private int[][] f;
    private int[][] g;
    private final int mod = (int) 1e9 + 7;

    public int[] pathsWithMaxScore(List<String> board) {
        n = board.size();
        this.board = board;
        f = new int[n][n];
        g = new int[n][n];
        for (var e : f) {
            Arrays.fill(e, -1);
        }
        f[n - 1][n - 1] = 0;
        g[n - 1][n - 1] = 1;
        for (int i = n - 1; i >= 0; --i) {
            for (int j = n - 1; j >= 0; --j) {
                update(i, j, i + 1, j);
                update(i, j, i, j + 1);
                update(i, j, i + 1, j + 1);
                if (f[i][j] != -1) {
                    char c = board.get(i).charAt(j);
                    if (c >= '0' && c <= '9') {
                        f[i][j] += (c - '0');
                    }
                }
            }
        }
        int[] ans = new int[2];
        if (f[0][0] != -1) {
            ans[0] = f[0][0];
            ans[1] = g[0][0];
        }
        return ans;
    }

    private void update(int i, int j, int x, int y) {
        if (x >= n || y >= n || f[x][y] == -1 || board.get(i).charAt(j) == 'X'
            || board.get(i).charAt(j) == 'S') {
            return;
        }
        if (f[x][y] > f[i][j]) {
            f[i][j] = f[x][y];
            g[i][j] = g[x][y];
        } else if (f[x][y] == f[i][j]) {
            g[i][j] = (g[i][j] + g[x][y]) % mod;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1301_Number_of_Paths_with_Max_Score _tcSol = new Solution1301_Number_of_Paths_with_Max_Score();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "board = [\"E23\",\"2X2\",\"12S\"]");
        try {
            List<String> board = LeetCodeUtils.list("E23", "2X2", "12S");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pathsWithMaxScore(board)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "board = [\"E12\",\"1X1\",\"21S\"]");
        try {
            List<String> board = LeetCodeUtils.list("E12", "1X1", "21S");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pathsWithMaxScore(board)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "board = [\"E11\",\"XXX\",\"11S\"]");
        try {
            List<String> board = LeetCodeUtils.list("E11", "XXX", "11S");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pathsWithMaxScore(board)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,0]");
        System.out.println();
    }
}