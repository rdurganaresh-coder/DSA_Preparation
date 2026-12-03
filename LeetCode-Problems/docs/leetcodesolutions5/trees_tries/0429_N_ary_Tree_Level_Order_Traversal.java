/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution0429_N_ary_Tree_Level_Order_Traversal {
    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        Deque<Node> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            List<Integer> t = new ArrayList<>();
            for (int n = q.size(); n > 0; --n) {
                root = q.poll();
                t.add(root.val);
                q.addAll(root.children);
            }
            ans.add(t);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0429_N_ary_Tree_Level_Order_Traversal _tcSol = new Solution0429_N_ary_Tree_Level_Order_Traversal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,null,3,2,4,null,5,6]");
        try {
            Node root = LeetCodeUtils.nary(new Integer[]{1, null, 3, 2, 4, null, 5, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.levelOrder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1],[3,2,4],[5,6]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]");
        try {
            Node root = LeetCodeUtils.nary(new Integer[]{1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10, null, null, 11, null, 12, null, 13, null, null, 14});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.levelOrder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1],[2,3,4,5],[6,7,8,9,10],[11,12,13],[14]]");
        System.out.println();
    }
}