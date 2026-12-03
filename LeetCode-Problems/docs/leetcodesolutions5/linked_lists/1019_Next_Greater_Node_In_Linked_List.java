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

class Solution1019_Next_Greater_Node_In_Linked_List {
    public int[] nextLargerNodes(ListNode head) {
        List<Integer> nums = new ArrayList<>();
        for (; head != null; head = head.next) {
            nums.add(head.val);
        }
        Deque<Integer> stk = new ArrayDeque<>();
        int n = nums.size();
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.isEmpty() && stk.peek() <= nums.get(i)) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                ans[i] = stk.peek();
            }
            stk.push(nums.get(i));
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1019_Next_Greater_Node_In_Linked_List _tcSol = new Solution1019_Next_Greater_Node_In_Linked_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [2,1,5]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{2, 1, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nextLargerNodes(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,5,0]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [2,7,4,3,5]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{2, 7, 4, 3, 5});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nextLargerNodes(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,0,5,5,0]");
        System.out.println();
    }
}