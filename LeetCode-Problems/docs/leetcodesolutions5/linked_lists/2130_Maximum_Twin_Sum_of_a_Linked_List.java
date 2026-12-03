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

class Solution2130_Maximum_Twin_Sum_of_a_Linked_List {
    public int pairSum(ListNode head) {
        List<Integer> s = new ArrayList<>();
        for (; head != null; head = head.next) {
            s.add(head.val);
        }
        int ans = 0, n = s.size();
        for (int i = 0; i < (n >> 1); ++i) {
            ans = Math.max(ans, s.get(i) + s.get(n - 1 - i));
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2130_Maximum_Twin_Sum_of_a_Linked_List _tcSol = new Solution2130_Maximum_Twin_Sum_of_a_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [5,4,2,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{5, 4, 2, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pairSum(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [4,2,2,3]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{4, 2, 2, 3});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pairSum(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [1,100000]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 100000});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.pairSum(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "100001");
        System.out.println();
    }
}