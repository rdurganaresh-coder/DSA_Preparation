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

class Solution0590_N_ary_Tree_Postorder_Traversal_3 {
    public List<Integer> postorder(Node root) {
        LinkedList<Integer> ans = new LinkedList<>();
        if (root == null) {
            return ans;
        }
        Deque<Node> stk = new ArrayDeque<>();
        stk.offer(root);
        while (!stk.isEmpty()) {
            root = stk.pollLast();
            ans.addFirst(root.val);
            for (Node child : root.children) {
                stk.offer(child);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0590_N_ary_Tree_Postorder_Traversal_3 _tcSol = new Solution0590_N_ary_Tree_Postorder_Traversal_3();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,null,3,2,4,null,5,6]");
        try {
            Node root = LeetCodeUtils.nary(new Integer[]{1, null, 3, 2, 4, null, 5, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.postorder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,6,3,2,4,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]");
        try {
            Node root = LeetCodeUtils.nary(new Integer[]{1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10, null, null, 11, null, 12, null, 13, null, null, 14});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.postorder(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,6,14,11,7,3,12,8,4,13,9,10,5,1]");
        System.out.println();
    }
}
