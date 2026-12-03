import util.*;

class TicTacToe0348 {
    private int n;
    private int[][] cnt;

    public TicTacToe0348(int n) {
        this.n = n;
        cnt = new int[2][(n << 1) + 2];
    }

    public int move(int row, int col, int player) {
        int[] cur = cnt[player - 1];
        ++cur[row];
        ++cur[n + col];
        if (row == col) {
            ++cur[n << 1];
        }
        if (row + col == n - 1) {
            ++cur[n << 1 | 1];
        }
        if (cur[row] == n || cur[n + col] == n || cur[n << 1] == n || cur[n << 1 | 1] == n) {
            return player;
        }
        return 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"TicTacToe\", \"move\", \"move\", \"move\", \"move\", \"move\", \"move\", \"move\"] [[3], [0, 0, 1], [0, 2, 2], [2, 2, 1], [1, 1, 2], [2, 0, 1], [1, 0, 2], [2, 1, 1]]");
        try {
            TicTacToe0348 _o = new TicTacToe0348(3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.move(0, 0, 1)));
            _r.add(LeetCodeUtils.show(_o.move(0, 2, 2)));
            _r.add(LeetCodeUtils.show(_o.move(2, 2, 1)));
            _r.add(LeetCodeUtils.show(_o.move(1, 1, 2)));
            _r.add(LeetCodeUtils.show(_o.move(2, 0, 1)));
            _r.add(LeetCodeUtils.show(_o.move(1, 0, 2)));
            _r.add(LeetCodeUtils.show(_o.move(2, 1, 1)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 0, 0, 0, 0, 0, 0, 1]");
        System.out.println();
    }
}

/**
 * Your TicTacToe0348 object will be instantiated and called as such:
 * TicTacToe0348 obj = new TicTacToe0348(n);
 * int param_1 = obj.move(row,col,player);
 */