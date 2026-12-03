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

class Solution1290_Convert_Binary_Number_in_a_Linked_List_to_Integer {
    public int getDecimalValue(ListNode head) {
        int ans = 0;
        for (; head != null; head = head.next) {
            ans = ans << 1 | head.val;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1290_Convert_Binary_Number_in_a_Linked_List_to_Integer _tcSol = new Solution1290_Convert_Binary_Number_in_a_Linked_List_to_Integer();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,0,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 0, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getDecimalValue(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [0]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{0});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getDecimalValue(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}