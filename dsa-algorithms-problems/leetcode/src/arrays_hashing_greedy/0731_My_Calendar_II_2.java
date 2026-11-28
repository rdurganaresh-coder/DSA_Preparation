package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Node0731_2 {
    Node0731_2 left;
    Node0731_2 right;
    int l;
    int r;
    int mid;
    int v;
    int add;
    public Node0731_2(int l, int r) {
        this.l = l;
        this.r = r;
        this.mid = (l + r) >> 1;
    }
}

class SegmentTree0731_2 {
    private Node0731_2 root = new Node0731_2(1, (int) 1e9 + 1);

    public SegmentTree0731_2() {
    }

    public void modify(int l, int r, int v) {
        modify(l, r, v, root);
    }

    public void modify(int l, int r, int v, Node0731_2 node) {
        if (l > r) {
            return;
        }
        if (node.l >= l && node.r <= r) {
            node.v += v;
            node.add += v;
            return;
        }
        pushdown(node);
        if (l <= node.mid) {
            modify(l, r, v, node.left);
        }
        if (r > node.mid) {
            modify(l, r, v, node.right);
        }
        pushup(node);
    }

    public int query(int l, int r) {
        return query(l, r, root);
    }

    public int query(int l, int r, Node0731_2 node) {
        if (l > r) {
            return 0;
        }
        if (node.l >= l && node.r <= r) {
            return node.v;
        }
        pushdown(node);
        int v = 0;
        if (l <= node.mid) {
            v = Math.max(v, query(l, r, node.left));
        }
        if (r > node.mid) {
            v = Math.max(v, query(l, r, node.right));
        }
        return v;
    }

    public void pushup(Node0731_2 node) {
        node.v = Math.max(node.left.v, node.right.v);
    }

    public void pushdown(Node0731_2 node) {
        if (node.left == null) {
            node.left = new Node0731_2(node.l, node.mid);
        }
        if (node.right == null) {
            node.right = new Node0731_2(node.mid + 1, node.r);
        }
        if (node.add != 0) {
            Node0731_2 left = node.left, right = node.right;
            left.add += node.add;
            right.add += node.add;
            left.v += node.add;
            right.v += node.add;
            node.add = 0;
        }
    }
}

class MyCalendarTwo0731_2 {
    private SegmentTree0731_2 tree = new SegmentTree0731_2();

    public MyCalendarTwo0731_2() {
    }

    public boolean book(int startTime, int endTime) {
        if (tree.query(startTime + 1, endTime) >= 2) {
            return false;
        }
        tree.modify(startTime + 1, endTime, 1);
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyCalendarTwo\", \"book\", \"book\", \"book\", \"book\", \"book\", \"book\"] [[], [10, 20], [50, 60], [10, 40], [5, 15], [5, 10], [25, 55]]");
        try {
            MyCalendarTwo0731_2 _o = new MyCalendarTwo0731_2();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.book(10, 20)));
            _r.add(LeetCodeUtils.show(_o.book(50, 60)));
            _r.add(LeetCodeUtils.show(_o.book(10, 40)));
            _r.add(LeetCodeUtils.show(_o.book(5, 15)));
            _r.add(LeetCodeUtils.show(_o.book(5, 10)));
            _r.add(LeetCodeUtils.show(_o.book(25, 55)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, true, true, false, true, true]");
        System.out.println();
    }
}

/**
 * Your MyCalendarTwo0731_2 object will be instantiated and called as such:
 * MyCalendarTwo0731_2 obj = new MyCalendarTwo0731_2();
 * boolean param_1 = obj.book(startTime,endTime);
 */
