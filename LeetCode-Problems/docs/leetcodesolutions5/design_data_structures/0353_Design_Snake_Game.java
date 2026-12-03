import util.*;

class SnakeGame0353 {
    private int m;
    private int n;
    private int[][] food;
    private int score;
    private int idx;
    private Deque<Integer> q = new ArrayDeque<>();
    private Set<Integer> vis = new HashSet<>();

    public SnakeGame0353(int width, int height, int[][] food) {
        m = height;
        n = width;
        this.food = food;
        q.offer(0);
        vis.add(0);
    }

    public int move(String direction) {
        int p = q.peekFirst();
        int i = p / n, j = p % n;
        int x = i, y = j;
        if ("U".equals(direction)) {
            --x;
        } else if ("D".equals(direction)) {
            ++x;
        } else if ("L".equals(direction)) {
            --y;
        } else {
            ++y;
        }
        if (x < 0 || x >= m || y < 0 || y >= n) {
            return -1;
        }
        if (idx < food.length && x == food[idx][0] && y == food[idx][1]) {
            ++score;
            ++idx;
        } else {
            int t = q.pollLast();
            vis.remove(t);
        }
        int cur = f(x, y);
        if (vis.contains(cur)) {
            return -1;
        }
        q.offerFirst(cur);
        vis.add(cur);
        return score;
    }

    private int f(int i, int j) {
        return i * n + j;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"SnakeGame\", \"move\", \"move\", \"move\", \"move\", \"move\", \"move\"] [[3, 2, [[1, 2], [0, 1]]], [\"R\"], [\"D\"], [\"R\"], [\"U\"], [\"L\"], [\"U\"]]");
        try {
            SnakeGame0353 _o = new SnakeGame0353(3, 2, new int[][]{new int[]{1, 2}, new int[]{0, 1}});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.move("R")));
            _r.add(LeetCodeUtils.show(_o.move("D")));
            _r.add(LeetCodeUtils.show(_o.move("R")));
            _r.add(LeetCodeUtils.show(_o.move("U")));
            _r.add(LeetCodeUtils.show(_o.move("L")));
            _r.add(LeetCodeUtils.show(_o.move("U")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 0, 0, 1, 1, 2, -1]");
        System.out.println();
    }
}

/**
 * Your SnakeGame0353 object will be instantiated and called as such:
 * SnakeGame0353 obj = new SnakeGame0353(width, height, food);
 * int param_1 = obj.move(direction);
 */