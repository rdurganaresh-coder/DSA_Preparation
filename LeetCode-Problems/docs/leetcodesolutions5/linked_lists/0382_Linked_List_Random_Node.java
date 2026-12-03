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

class Solution0382_Linked_List_Random_Node {
    private ListNode head;
    private Random random = new Random();

    public Solution0382_Linked_List_Random_Node(ListNode head) {
        this.head = head;
    }

    public int getRandom() {
        int ans = 0, n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            ++n;
            int x = 1 + random.nextInt(n);
            if (n == x) {
                ans = node.val;
            }
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int getRandom(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0382_Linked_List_Random_Node (unsupported types (int getRandom(...)))");
        System.out.println("  Status  : Ready (custom constructor/method required)");
    }
}

/**
 * Your Solution0382_Linked_List_Random_Node object will be instantiated and called as such:
 * Solution0382_Linked_List_Random_Node obj = new Solution0382_Linked_List_Random_Node(head);
 * int param_1 = obj.getRandom();
 */