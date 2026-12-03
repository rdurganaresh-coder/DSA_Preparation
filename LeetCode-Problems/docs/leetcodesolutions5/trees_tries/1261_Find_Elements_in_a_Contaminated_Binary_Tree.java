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

class FindElements1261 {
    private Set<Integer> s = new HashSet<>();

    public FindElements1261(TreeNode root) {
        root.val = 0;
        dfs(root);
    }

    public boolean find(int target) {
        return s.contains(target);
    }

    private void dfs(TreeNode root) {
        s.add(root.val);
        if (root.left != null) {
            root.left.val = root.val * 2 + 1;
            dfs(root.left);
        }
        if (root.right != null) {
            root.right.val = root.val * 2 + 2;
            dfs(root.right);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"FindElements\",\"find\",\"find\"] [[[-1,null,-1]],[1],[2]]");
        try {
            FindElements1261 _o = new FindElements1261(LeetCodeUtils.tree(new Integer[]{-1, null, -1}));
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.find(1)));
            _r.add(LeetCodeUtils.show(_o.find(2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,false,true]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"FindElements\",\"find\",\"find\",\"find\"] [[[-1,-1,-1,-1,-1]],[1],[3],[5]]");
        try {
            FindElements1261 _o = new FindElements1261(LeetCodeUtils.tree(new Integer[]{-1, -1, -1, -1, -1}));
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.find(1)));
            _r.add(LeetCodeUtils.show(_o.find(3)));
            _r.add(LeetCodeUtils.show(_o.find(5)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,true,true,false]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "[\"FindElements\",\"find\",\"find\",\"find\",\"find\"] [[[-1,null,-1,-1,null,-1]],[2],[3],[4],[5]]");
        try {
            FindElements1261 _o = new FindElements1261(LeetCodeUtils.tree(new Integer[]{-1, null, -1, -1, null, -1}));
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.find(2)));
            _r.add(LeetCodeUtils.show(_o.find(3)));
            _r.add(LeetCodeUtils.show(_o.find(4)));
            _r.add(LeetCodeUtils.show(_o.find(5)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,true,false,false,true]");
        System.out.println();
    }
}

/**
 * Your FindElements1261 object will be instantiated and called as such:
 * FindElements1261 obj = new FindElements1261(root);
 * boolean param_1 = obj.find(target);
 */