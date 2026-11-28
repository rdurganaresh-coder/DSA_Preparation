package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Node0715 {
    Node0715 left;
    Node0715 right;
    int add;
    boolean v;
}

class SegmentTree0715 {
    private Node0715 root = new Node0715();

    public SegmentTree0715() {
    }

    public void modify(int left, int right, int v) {
        modify(left, right, v, 1, (int) 1e9, root);
    }

    public void modify(int left, int right, int v, int l, int r, Node0715 node) {
        if (l >= left && r <= right) {
            node.v = v == 1;
            node.add = v;
            return;
        }
        pushdown(node);
        int mid = (l + r) >> 1;
        if (left <= mid) {
            modify(left, right, v, l, mid, node.left);
        }
        if (right > mid) {
            modify(left, right, v, mid + 1, r, node.right);
        }
        pushup(node);
    }

    public boolean query(int left, int right) {
        return query(left, right, 1, (int) 1e9, root);
    }

    public boolean query(int left, int right, int l, int r, Node0715 node) {
        if (l >= left && r <= right) {
            return node.v;
        }
        pushdown(node);
        int mid = (l + r) >> 1;
        boolean v = true;
        if (left <= mid) {
            v = v && query(left, right, l, mid, node.left);
        }
        if (right > mid) {
            v = v && query(left, right, mid + 1, r, node.right);
        }
        return v;
    }

    public void pushup(Node0715 node) {
        node.v = node.left != null && node.left.v && node.right != null && node.right.v;
    }

    public void pushdown(Node0715 node) {
        if (node.left == null) {
            node.left = new Node0715();
        }
        if (node.right == null) {
            node.right = new Node0715();
        }
        if (node.add != 0) {
            node.left.add = node.add;
            node.right.add = node.add;
            node.left.v = node.add == 1;
            node.right.v = node.add == 1;
            node.add = 0;
        }
    }
}

class RangeModule0715 {
    private SegmentTree0715 tree = new SegmentTree0715();

    public RangeModule0715() {
    }

    public void addRange(int left, int right) {
        tree.modify(left, right - 1, 1);
    }

    public boolean queryRange(int left, int right) {
        return tree.query(left, right - 1);
    }

    public void removeRange(int left, int right) {
        tree.modify(left, right - 1, -1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"RangeModule\", \"addRange\", \"removeRange\", \"queryRange\", \"queryRange\", \"queryRange\"] [[], [10, 20], [14, 16], [10, 14], [13, 15], [16, 17]]");
        try {
            RangeModule0715 _o = new RangeModule0715();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.addRange(10, 20);
            _r.add("null");
            _o.removeRange(14, 16);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.queryRange(10, 14)));
            _r.add(LeetCodeUtils.show(_o.queryRange(13, 15)));
            _r.add(LeetCodeUtils.show(_o.queryRange(16, 17)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, true, false, true]");
        System.out.println();
    }
}

/**
 * Your RangeModule0715 object will be instantiated and called as such:
 * RangeModule0715 obj = new RangeModule0715();
 * obj.addRange(left,right);
 * boolean param_2 = obj.queryRange(left,right);
 * obj.removeRange(left,right);
 */