import util.*;

class Solution2096_Step_By_Step_Directions_From_a_Binary_Tree_Node_to_Another {
    public String getDirections(TreeNode root, int startValue, int destValue) {
        TreeNode node = lca(root, startValue, destValue);
        StringBuilder pathToStart = new StringBuilder();
        StringBuilder pathToDest = new StringBuilder();
        dfs(node, startValue, pathToStart);
        dfs(node, destValue, pathToDest);
        return "U".repeat(pathToStart.length()) + pathToDest.toString();
    }

    private TreeNode lca(TreeNode node, int p, int q) {
        if (node == null || node.val == p || node.val == q) {
            return node;
        }
        TreeNode left = lca(node.left, p, q);
        TreeNode right = lca(node.right, p, q);
        if (left != null && right != null) {
            return node;
        }
        return left != null ? left : right;
    }

    private boolean dfs(TreeNode node, int x, StringBuilder path) {
        if (node == null) {
            return false;
        }
        if (node.val == x) {
            return true;
        }
        path.append('L');
        if (dfs(node.left, x, path)) {
            return true;
        }
        path.setCharAt(path.length() - 1, 'R');
        if (dfs(node.right, x, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1);
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2096_Step_By_Step_Directions_From_a_Binary_Tree_Node_to_Another _tcSol = new Solution2096_Step_By_Step_Directions_From_a_Binary_Tree_Node_to_Another();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [5,1,2,3,null,6,4], startValue = 3, destValue = 6");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{5, 1, 2, 3, null, 6, 4});
            int startValue = 3;
            int destValue = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getDirections(root, startValue, destValue)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"UURL\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [2,1], startValue = 2, destValue = 1");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{2, 1});
            int startValue = 2;
            int destValue = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getDirections(root, startValue, destValue)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"L\"");
        System.out.println();
    }
}
