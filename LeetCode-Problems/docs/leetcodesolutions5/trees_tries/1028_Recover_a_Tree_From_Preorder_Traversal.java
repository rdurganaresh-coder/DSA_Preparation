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

class Solution1028_Recover_a_Tree_From_Preorder_Traversal {
    public TreeNode recoverFromPreorder(String traversal) {
        Stack<TreeNode> stack = new Stack<>();
        int i = 0;

        while (i < traversal.length()) {
            int depth = 0;
            while (i < traversal.length() && traversal.charAt(i) == '-') {
                depth++;
                i++;
            }

            int num = 0;
            while (i < traversal.length() && Character.isDigit(traversal.charAt(i))) {
                num = num * 10 + (traversal.charAt(i) - '0');
                i++;
            }

            // Create the new node
            TreeNode newNode = new TreeNode(num);

            while (stack.size() > depth) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                if (stack.peek().left == null) {
                    stack.peek().left = newNode;
                } else {
                    stack.peek().right = newNode;
                }
            }

            stack.push(newNode);
        }
        return stack.isEmpty() ? null : stack.get(0);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1028_Recover_a_Tree_From_Preorder_Traversal _tcSol = new Solution1028_Recover_a_Tree_From_Preorder_Traversal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "traversal = \"1-2--3--4-5--6--7\"");
        try {
            String traversal = "1-2--3--4-5--6--7";
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.recoverFromPreorder(traversal))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,5,3,4,6,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "traversal = \"1-2--3---4-5--6---7\"");
        try {
            String traversal = "1-2--3---4-5--6---7";
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.recoverFromPreorder(traversal))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,5,3,null,6,null,4,null,7]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "traversal = \"1-401--349---90--88\"");
        try {
            String traversal = "1-401--349---90--88";
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.recoverFromPreorder(traversal))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,401,null,349,88,90]");
        System.out.println();
    }
}
