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

class Solution1214_Two_Sum_BSTs {
    private List<Integer>[] nums = new List[2];

    public boolean twoSumBSTs(TreeNode root1, TreeNode root2, int target) {
        Arrays.setAll(nums, k -> new ArrayList<>());
        dfs(root1, 0);
        dfs(root2, 1);
        int i = 0, j = nums[1].size() - 1;
        while (i < nums[0].size() && j >= 0) {
            int x = nums[0].get(i) + nums[1].get(j);
            if (x == target) {
                return true;
            }
            if (x < target) {
                ++i;
            } else {
                --j;
            }
        }
        return false;
    }

    private void dfs(TreeNode root, int i) {
        if (root == null) {
            return;
        }
        dfs(root.left, i);
        nums[i].add(root.val);
        dfs(root.right, i);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1214_Two_Sum_BSTs _tcSol = new Solution1214_Two_Sum_BSTs();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root1 = [2,1,4], root2 = [1,0,3], target = 5");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{2, 1, 4});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{1, 0, 3});
            int target = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.twoSumBSTs(root1, root2, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root1 = [0,-10,10], root2 = [5,1,7,0,2], target = 18");
        try {
            TreeNode root1 = LeetCodeUtils.tree(new Integer[]{0, -10, 10});
            TreeNode root2 = LeetCodeUtils.tree(new Integer[]{5, 1, 7, 0, 2});
            int target = 18;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.twoSumBSTs(root1, root2, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}