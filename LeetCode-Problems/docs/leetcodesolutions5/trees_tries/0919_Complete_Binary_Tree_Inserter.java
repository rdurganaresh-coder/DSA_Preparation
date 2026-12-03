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

class CBTInserter0919 {
    private List<TreeNode> tree = new ArrayList<>();

    public CBTInserter0919(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            for (int i = q.size(); i > 0; --i) {
                TreeNode node = q.poll();
                tree.add(node);
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }
        }
    }

    public int insert(int val) {
        TreeNode p = tree.get((tree.size() - 1) / 2);
        TreeNode node = new TreeNode(val);
        tree.add(node);
        if (p.left == null) {
            p.left = node;
        } else {
            p.right = node;
        }
        return p.val;
    }

    public TreeNode get_root() {
        return tree.get(0);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"CBTInserter\", \"insert\", \"insert\", \"get_root\"] [[[1, 2]], [3], [4], []]");
        try {
            CBTInserter0919 _o = new CBTInserter0919(LeetCodeUtils.tree(new Integer[]{1, 2}));
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.insert(3)));
            _r.add(LeetCodeUtils.show(_o.insert(4)));
            _r.add(LeetCodeUtils.show(LeetCodeUtils.treeStr(_o.get_root())));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1, 2, [1, 2, 3, 4]]");
        System.out.println();
    }
}

/**
 * Your CBTInserter0919 object will be instantiated and called as such:
 * CBTInserter0919 obj = new CBTInserter0919(root);
 * int param_1 = obj.insert(val);
 * TreeNode param_2 = obj.get_root();
 */