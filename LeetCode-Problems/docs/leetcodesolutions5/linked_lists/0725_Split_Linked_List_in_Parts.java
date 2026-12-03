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

class Solution0725_Split_Linked_List_in_Parts {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int n = 0;
        for (ListNode cur = head; cur != null; cur = cur.next) {
            ++n;
        }
        int cnt = n / k, mod = n % k;
        ListNode[] ans = new ListNode[k];
        ListNode cur = head;
        for (int i = 0; i < k && cur != null; ++i) {
            ans[i] = cur;
            int m = cnt + (i < mod ? 1 : 0);
            for (int j = 1; j < m; ++j) {
                cur = cur.next;
            }
            ListNode nxt = cur.next;
            cur.next = null;
            cur = nxt;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0725_Split_Linked_List_in_Parts _tcSol = new Solution0725_Split_Linked_List_in_Parts();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3], k = 5");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3});
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitListToParts(head, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1],[2],[3],[],[]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,2,3,4,5,6,7,8,9,10], k = 3");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitListToParts(head, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,2,3,4],[5,6,7],[8,9,10]]");
        System.out.println();
    }
}