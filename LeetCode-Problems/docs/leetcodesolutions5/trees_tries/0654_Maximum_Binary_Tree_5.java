/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
import util.*;

class Solution0654_Maximum_Binary_Tree_5 {
    private SegmentTree0654_5 tree;
    private int[] nums;
    private static int[] d = new int[1010];

    public TreeNode constructMaximumBinaryTree(int[] nums) {
        int n = nums.length;
        this.nums = nums;
        tree = new SegmentTree0654_5(nums);
        for (int i = 0; i < n; ++i) {
            d[nums[i]] = i + 1;
        }
        TreeNode root = null;
        Deque<Frame> stk = new ArrayDeque<>();
        stk.push(new Frame(1, n, null, 0));
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            if (cur.l > cur.r) {
                continue;
            }
            int val = tree.query(1, cur.l, cur.r);
            TreeNode node = new TreeNode(val);
            if (cur.parent == null) {
                root = node;
            } else if (cur.side == 0) {
                cur.parent.left = node;
            } else {
                cur.parent.right = node;
            }
            int i = d[val];
            stk.push(new Frame(i + 1, cur.r, node, 1));
            stk.push(new Frame(cur.l, i - 1, node, 0));
        }
        return root;
    }

    private static class Frame {
        int l, r, side;
        TreeNode parent;

        Frame(int l, int r, TreeNode parent, int side) {
            this.l = l;
            this.r = r;
            this.parent = parent;
            this.side = side;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0654_Maximum_Binary_Tree_5 _tcSol = new Solution0654_Maximum_Binary_Tree_5();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,2,1,6,0,5]");
        try {
            int[] nums = new int[]{3, 2, 1, 6, 0, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.constructMaximumBinaryTree(nums))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[6,3,5,null,2,0,null,null,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,2,1]");
        try {
            int[] nums = new int[]{3, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.constructMaximumBinaryTree(nums))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,null,2,null,1]");
        System.out.println();
    }
}

class Node0654_5 {
    int l;
    int r;
    int v;
}

class SegmentTree0654_5 {
    Node0654_5[] tr;
    int[] nums;

    public SegmentTree0654_5(int[] nums) {
        int n = nums.length;
        this.nums = nums;
        tr = new Node0654_5[n << 2];
        for (int i = 0; i < tr.length; ++i) {
            tr[i] = new Node0654_5();
        }
        build(1, 1, n);
    }

    private void build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        if (l == r) {
            tr[u].v = nums[l - 1];
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    public int query(int u, int l, int r) {
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u].v;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        int v = 0;
        if (l <= mid) {
            v = query(u << 1, l, r);
        }
        if (r > mid) {
            v = Math.max(v, query(u << 1 | 1, l, r));
        }
        return v;
    }

    private void pushup(int u) {
        tr[u].v = Math.max(tr[u << 1].v, tr[u << 1 | 1].v);
    }
}
