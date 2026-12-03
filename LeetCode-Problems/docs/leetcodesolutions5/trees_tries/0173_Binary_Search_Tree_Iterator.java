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

class BSTIterator0173 {
    private int cur = 0;
    private List<Integer> vals = new ArrayList<>();

    public BSTIterator0173(TreeNode root) {
        inorder(root);
    }

    public int next() {
        return vals.get(cur++);
    }

    public boolean hasNext() {
        return cur < vals.size();
    }

    private void inorder(TreeNode root) {
        if (root != null) {
            inorder(root.left);
            vals.add(root.val);
            inorder(root.right);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"BSTIterator\", \"next\", \"next\", \"hasNext\", \"next\", \"hasNext\", \"next\", \"hasNext\", \"next\", \"hasNext\"] [[[7, 3, 15, null, null, 9, 20]], [], [], [], [], [], [], [], [], []]");
        try {
            BSTIterator0173 _o = new BSTIterator0173(LeetCodeUtils.tree(new Integer[]{7, 3, 15, null, null, 9, 20}));
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 3, 7, true, 9, true, 15, true, 20, false]");
        System.out.println();
    }
}

/**
 * Your BSTIterator0173 object will be instantiated and called as such:
 * BSTIterator0173 obj = new BSTIterator0173(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */