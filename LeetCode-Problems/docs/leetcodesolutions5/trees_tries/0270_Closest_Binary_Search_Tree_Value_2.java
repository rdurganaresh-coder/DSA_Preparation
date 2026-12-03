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

class Solution0270_Closest_Binary_Search_Tree_Value_2 {
    public int closestValue(TreeNode root, double target) {
        int ans = root.val;
        double diff = Double.MAX_VALUE;
        while (root != null) {
            double nxt = Math.abs(root.val - target);
            if (nxt < diff || (nxt == diff && root.val < ans)) {
                diff = nxt;
                ans = root.val;
            }
            root = target < root.val ? root.left : root.right;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0270_Closest_Binary_Search_Tree_Value_2 _tcSol = new Solution0270_Closest_Binary_Search_Tree_Value_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [4,2,5,1,3], target = 3.714286");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{4, 2, 5, 1, 3});
            double target = 3.714286;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.closestValue(root, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1], target = 4.428571");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1});
            double target = 4.428571;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.closestValue(root, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}