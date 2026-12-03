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

class BSTIterator0173_2 {
    private Deque<TreeNode> stack = new LinkedList<>();

    public BSTIterator0173_2(TreeNode root) {
        for (; root != null; root = root.left) {
            stack.offerLast(root);
        }
    }

    public int next() {
        TreeNode cur = stack.pollLast();
        for (TreeNode node = cur.right; node != null; node = node.left) {
            stack.offerLast(node);
        }
        return cur.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"BSTIterator\", \"next\", \"next\", \"hasNext\", \"next\", \"hasNext\", \"next\", \"hasNext\", \"next\", \"hasNext\"] [[[7, 3, 15, null, null, 9, 20]], [], [], [], [], [], [], [], [], []]");
        try {
            BSTIterator0173_2 _o = new BSTIterator0173_2(LeetCodeUtils.tree(new Integer[]{7, 3, 15, null, null, 9, 20}));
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
 * Your BSTIterator0173_2 object will be instantiated and called as such:
 * BSTIterator0173_2 obj = new BSTIterator0173_2(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */