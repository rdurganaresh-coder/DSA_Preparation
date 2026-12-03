import util.*;

class PersistentUnionFind1724 {
    private final int inf = 1 << 30;
    private int[] rank;
    private int[] parent;
    private int[] version;

    public PersistentUnionFind1724(int n) {
        rank = new int[n];
        parent = new int[n];
        version = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            version[i] = inf;
        }
    }

    public int find(int x, int t) {
        if (parent[x] == x || version[x] >= t) {
            return x;
        }
        return find(parent[x], t);
    }

    public boolean union(int a, int b, int t) {
        int pa = find(a, inf);
        int pb = find(b, inf);
        if (pa == pb) {
            return false;
        }
        if (rank[pa] > rank[pb]) {
            version[pb] = t;
            parent[pb] = pa;
        } else {
            version[pa] = t;
            parent[pa] = pb;
            if (rank[pa] == rank[pb]) {
                rank[pb]++;
            }
        }
        return true;
    }
}

class DistanceLimitedPathsExist1724 {
    private PersistentUnionFind1724 puf;

    public DistanceLimitedPathsExist1724(int n, int[][] edgeList) {
        puf = new PersistentUnionFind1724(n);
        Arrays.sort(edgeList, (a, b) -> a[2] - b[2]);
        for (var e : edgeList) {
            puf.union(e[0], e[1], e[2]);
        }
    }

    public boolean query(int p, int q, int limit) {
        return puf.find(p, limit) == puf.find(q, limit);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"DistanceLimitedPathsExist\", \"query\", \"query\", \"query\", \"query\"] [[6, [[0, 2, 4], [0, 3, 2], [1, 2, 3], [2, 3, 1], [4, 5, 5]]], [2, 3, 2], [1, 3, 3], [2, 0, 3], [0, 5, 6]]");
        try {
            DistanceLimitedPathsExist1724 _o = new DistanceLimitedPathsExist1724(6, new int[][]{new int[]{0, 2, 4}, new int[]{0, 3, 2}, new int[]{1, 2, 3}, new int[]{2, 3, 1}, new int[]{4, 5, 5}});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.query(2, 3, 2)));
            _r.add(LeetCodeUtils.show(_o.query(1, 3, 3)));
            _r.add(LeetCodeUtils.show(_o.query(2, 0, 3)));
            _r.add(LeetCodeUtils.show(_o.query(0, 5, 6)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, false, true, false]");
        System.out.println();
    }
}

/**
 * Your DistanceLimitedPathsExist1724 object will be instantiated and called as such:
 * DistanceLimitedPathsExist1724 obj = new DistanceLimitedPathsExist1724(n, edgeList);
 * boolean param_1 = obj.query(p,q,limit);
 */