import util.*;

class TreeAncestor1483 {
    private int[][] p;

    public TreeAncestor1483(int n, int[] parent) {
        p = new int[n][18];
        for (var e : p) {
            Arrays.fill(e, -1);
        }
        for (int i = 0; i < n; ++i) {
            p[i][0] = parent[i];
        }
        for (int j = 1; j < 18; ++j) {
            for (int i = 0; i < n; ++i) {
                if (p[i][j - 1] == -1) {
                    continue;
                }
                p[i][j] = p[p[i][j - 1]][j - 1];
            }
        }
    }

    public int getKthAncestor(int node, int k) {
        for (int i = 17; i >= 0; --i) {
            if (((k >> i) & 1) == 1) {
                node = p[node][i];
                if (node == -1) {
                    break;
                }
            }
        }
        return node;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"TreeAncestor\", \"getKthAncestor\", \"getKthAncestor\", \"getKthAncestor\"] [[7, [-1, 0, 0, 1, 1, 2, 2]], [3, 1], [5, 2], [6, 3]]");
        try {
            TreeAncestor1483 _o = new TreeAncestor1483(7, new int[]{-1, 0, 0, 1, 1, 2, 2});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getKthAncestor(3, 1)));
            _r.add(LeetCodeUtils.show(_o.getKthAncestor(5, 2)));
            _r.add(LeetCodeUtils.show(_o.getKthAncestor(6, 3)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1, 0, -1]");
        System.out.println();
    }
}

/**
 * Your TreeAncestor1483 object will be instantiated and called as such:
 * TreeAncestor1483 obj = new TreeAncestor1483(n, parent);
 * int param_1 = obj.getKthAncestor(node,k);
 */