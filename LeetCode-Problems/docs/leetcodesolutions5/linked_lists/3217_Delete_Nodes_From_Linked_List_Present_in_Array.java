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

class Solution3217_Delete_Nodes_From_Linked_List_Present_in_Array {
    public ListNode modifiedList(int[] nums, ListNode head) {
        Set<Integer> s = new HashSet<>();
        for (int x : nums) {
            s.add(x);
        }
        ListNode dummy = new ListNode(0, head);
        for (ListNode pre = dummy; pre.next != null;) {
            if (s.contains(pre.next.val)) {
                pre.next = pre.next.next;
            } else {
                pre = pre.next;
            }
        }
        return dummy.next;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3217_Delete_Nodes_From_Linked_List_Present_in_Array _tcSol = new Solution3217_Delete_Nodes_From_Linked_List_Present_in_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3], head = [1,2,3,4,5]");
        try {
            int[] nums = new int[]{1, 2, 3};
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.modifiedList(nums, head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1], head = [1,2,1,2,1,2]");
        try {
            int[] nums = new int[]{1};
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 1, 2, 1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.modifiedList(nums, head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,2,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [5], head = [1,2,3,4]");
        try {
            int[] nums = new int[]{5};
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 2, 3, 4});
            System.out.println("  Output  : " + LeetCodeUtils.show(LeetCodeUtils.listStr(_tcSol.modifiedList(nums, head))));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4]");
        System.out.println();
    }
}