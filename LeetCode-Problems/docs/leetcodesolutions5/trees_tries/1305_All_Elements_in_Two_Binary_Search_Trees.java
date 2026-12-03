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

class Solution1305_All_Elements_in_Two_Binary_Search_Trees {
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        dfs(root1, a);
        dfs(root2, b);
        int m = a.size(), n = b.size();
        int i = 0, j = 0;
        List<Integer> ans = new ArrayList<>();
        while (i < m && j < n) {
            if (a.get(i) <= b.get(j)) {
                ans.add(a.get(i++));
            } else {
                ans.add(b.get(j++));
            }
        }
        while (i < m) {
            ans.add(a.get(i++));
        }
        while (j < n) {
            ans.add(b.get(j++));
        }
        return ans;
    }

    private void dfs(TreeNode root, List<Integer> nums) {
        if (root == null) {
            return;
        }
        dfs(root.left, nums);
        nums.add(root.val);
        dfs(root.right, nums);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1305_All_Elements_in_Two_Binary_Search_Trees _tcSol = new Solution1305_All_Elements_in_Two_Binary_Search_Trees();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root1 = [2,1,4], root2 = [1,0,3]");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{2, 1, 4});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{1, 0, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getAllElements(root1, root2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,1,2,3,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root1 = [1,null,8], root2 = [8,1]");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{1, null, 8});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{8, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getAllElements(root1, root2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,8,8]");
        System.out.println();
    }
}
