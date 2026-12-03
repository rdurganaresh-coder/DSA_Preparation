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

class Solution0817_Linked_List_Components {
    public int numComponents(ListNode head, int[] nums) {
        int ans = 0;
        Set<Integer> s = new HashSet<>();
        for (int v : nums) {
            s.add(v);
        }
        while (head != null) {
            while (head != null && !s.contains(head.val)) {
                head = head.next;
            }
            ans += head != null ? 1 : 0;
            while (head != null && s.contains(head.val)) {
                head = head.next;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0817_Linked_List_Components _tcSol = new Solution0817_Linked_List_Components();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [0,1,2,3], nums = [0,1,3]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{0, 1, 2, 3});
            int[] nums = new int[]{0, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numComponents(head, nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [0,1,2,3,4], nums = [0,3,1,4]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{0, 1, 2, 3, 4});
            int[] nums = new int[]{0, 3, 1, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numComponents(head, nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}