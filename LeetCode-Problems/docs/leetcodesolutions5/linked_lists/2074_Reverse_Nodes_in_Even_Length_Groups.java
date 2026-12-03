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

class Solution2074_Reverse_Nodes_in_Even_Length_Groups {
    public ListNode reverseEvenLengthGroups(ListNode head) {
        int n = 0;
        for (ListNode t = head; t != null; t = t.next) {
            ++n;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        int l = 1;
        for (; (1 + l) * l / 2 <= n && prev != null; ++l) {
            if (l % 2 == 0) {
                ListNode node = prev.next;
                prev.next = reverse(node, l);
            }
            for (int i = 0; i < l && prev != null; ++i) {
                prev = prev.next;
            }
        }
        int left = n - l * (l - 1) / 2;
        if (left > 0 && left % 2 == 0) {
            ListNode node = prev.next;
            prev.next = reverse(node, left);
        }
        return dummy.next;
    }

    private ListNode reverse(ListNode head, int l) {
        ListNode prev = null;
        ListNode cur = head;
        ListNode tail = cur;
        int i = 0;
        while (cur != null && i < l) {
            ListNode t = cur.next;
            cur.next = prev;
            prev = cur;
            cur = t;
            ++i;
        }
        tail.next = cur;
        return prev;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2074_Reverse_Nodes_in_Even_Length_Groups _tcSol = new Solution2074_Reverse_Nodes_in_Even_Length_Groups();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [5,2,6,3,9,1,7,3,8,4]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{5, 2, 6, 3, 9, 1, 7, 3, 8, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.reverseEvenLengthGroups(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,6,2,3,9,1,4,8,3,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [1,1,0,6]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 1, 0, 6});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.reverseEvenLengthGroups(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,0,1,6]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [1,1,0,6,5]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 1, 0, 6, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.reverseEvenLengthGroups(head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,0,1,5,6]");
        System.out.println();
    }
}