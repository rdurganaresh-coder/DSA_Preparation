/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
import util.*;

class Solution2326_Spiral_Matrix_IV {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] ans = new int[m][n];
        for (var row : ans) {
            Arrays.fill(row, -1);
        }
        int i = 0, j = 0, k = 0;
        final int[] dirs = {0, 1, 0, -1, 0};
        while (true) {
            ans[i][j] = head.val;
            head = head.next;
            if (head == null) {
                break;
            }
            while (true) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && ans[x][y] == -1) {
                    i = x;
                    j = y;
                    break;
                }
                k = (k + 1) % 4;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2326_Spiral_Matrix_IV _tcSol = new Solution2326_Spiral_Matrix_IV();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "m = 3, n = 5, head = [3,0,2,6,8,1,7,9,4,2,5,5,0]");
        try {
            int m = 3;
            int n = 5;
            ListNode head = LeetCodeUtils.listNode(new int[]{3, 0, 2, 6, 8, 1, 7, 9, 4, 2, 5, 5, 0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.spiralMatrix(m, n, head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[3,0,2,6,8],[5,0,-1,-1,1],[5,2,4,9,7]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "m = 1, n = 4, head = [0,1,2]");
        try {
            int m = 1;
            int n = 4;
            ListNode head = LeetCodeUtils.listNode(new int[]{0, 1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.spiralMatrix(m, n, head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[0,1,2,-1]]");
        System.out.println();
    }
}