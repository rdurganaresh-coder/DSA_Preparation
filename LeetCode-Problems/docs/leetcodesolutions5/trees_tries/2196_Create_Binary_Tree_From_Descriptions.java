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

class Solution2196_Create_Binary_Tree_From_Descriptions {
    public TreeNode createBinaryTree(int[][] descriptions) {
        Map<Integer, TreeNode> nodes = new HashMap<>();
        Set<Integer> children = new HashSet<>();
        for (var d : descriptions) {
            int parent = d[0], child = d[1], isLeft = d[2];
            if (!nodes.containsKey(parent)) {
                nodes.put(parent, new TreeNode(parent));
            }
            if (!nodes.containsKey(child)) {
                nodes.put(child, new TreeNode(child));
            }
            if (isLeft == 1) {
                nodes.get(parent).left = nodes.get(child);
            } else {
                nodes.get(parent).right = nodes.get(child);
            }
            children.add(child);
        }
        for (var e : nodes.entrySet()) {
            if (!children.contains(e.getKey())) {
                return e.getValue();
            }
        }
        return null;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2196_Create_Binary_Tree_From_Descriptions _tcSol = new Solution2196_Create_Binary_Tree_From_Descriptions();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "descriptions = [[20,15,1],[20,17,0],[50,20,1],[50,80,0],[80,19,1]]");
        try {
            int[][] descriptions = new int[][]{new int[]{20, 15, 1}, new int[]{20, 17, 0}, new int[]{50, 20, 1}, new int[]{50, 80, 0}, new int[]{80, 19, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.createBinaryTree(descriptions))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[50,20,80,15,17,19]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "descriptions = [[1,2,1],[2,3,0],[3,4,1]]");
        try {
            int[][] descriptions = new int[][]{new int[]{1, 2, 1}, new int[]{2, 3, 0}, new int[]{3, 4, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.treeStr(_tcSol.createBinaryTree(descriptions))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,null,null,3,4]");
        System.out.println();
    }
}