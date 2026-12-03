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

class Solution3062_Winner_of_the_Linked_List_Game {
    public String gameResult(ListNode head) {
        int odd = 0, even = 0;
        for (; head != null; head = head.next.next) {
            int a = head.val;
            int b = head.next.val;
            odd += a < b ? 1 : 0;
            even += a > b ? 1 : 0;
        }
        if (odd > even) {
            return "Odd";
        }
        if (odd < even) {
            return "Even";
        }
        return "Tie";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3062_Winner_of_the_Linked_List_Game _tcSol = new Solution3062_Winner_of_the_Linked_List_Game();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [2,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{2, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.gameResult(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Even\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [2,5,4,7,20,5]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{2, 5, 4, 7, 20, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.gameResult(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Odd\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [4,5,2,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{4, 5, 2, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.gameResult(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Tie\"");
        System.out.println();
    }
}