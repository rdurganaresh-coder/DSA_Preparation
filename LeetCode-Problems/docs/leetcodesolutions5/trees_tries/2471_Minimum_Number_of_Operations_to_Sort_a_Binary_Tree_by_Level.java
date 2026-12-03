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

class Solution2471_Minimum_Number_of_Operations_to_Sort_a_Binary_Tree_by_Level {
    public int minimumOperations(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int ans = 0;
        while (!q.isEmpty()) {
            List<Integer> t = new ArrayList<>();
            for (int n = q.size(); n > 0; --n) {
                TreeNode node = q.poll();
                t.add(node.val);
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }
            ans += f(t);
        }
        return ans;
    }

    private int f(List<Integer> t) {
        int n = t.size();
        List<Integer> alls = new ArrayList<>(t);
        alls.sort((a, b) -> a - b);
        Map<Integer, Integer> m = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            m.put(alls.get(i), i);
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; ++i) {
            arr[i] = m.get(t.get(i));
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            while (arr[i] != i) {
                swap(arr, i, arr[i]);
                ++ans;
            }
        }
        return ans;
    }

    private void swap(int[] arr, int i, int j) {
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2471_Minimum_Number_of_Operations_to_Sort_a_Binary_Tree_by_Level _tcSol = new Solution2471_Minimum_Number_of_Operations_to_Sort_a_Binary_Tree_by_Level();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "root = [1,4,3,7,6,8,5,null,null,null,null,9,null,10]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 4, 3, 7, 6, 8, 5, null, null, null, null, 9, null, 10});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperations(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "root = [1,3,2,7,6,5,4]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 3, 2, 7, 6, 5, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperations(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "root = [1,2,3,4,5,6]");
        try {
            TreeNode root = LeetCodeUtils.tree(new Integer[]{1, 2, 3, 4, 5, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperations(root)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}