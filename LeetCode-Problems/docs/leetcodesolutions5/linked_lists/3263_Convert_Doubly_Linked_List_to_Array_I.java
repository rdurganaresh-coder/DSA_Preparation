/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public Node prev;
    public Node next;
};
*/

class Solution3263_Convert_Doubly_Linked_List_to_Array_I {
    public int[] toArray(Node head) {
        List<Integer> ans = new ArrayList<>();
        for (; head != null; head = head.next) {
            ans.add(head.val);
        }
        return ans.stream().mapToInt(i -> i).toArray();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3263_Convert_Doubly_Linked_List_to_Array_I _tcSol = new Solution3263_Convert_Doubly_Linked_List_to_Array_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [1,2,3,4,3,2,1]");
        try {
            Node head = LeetCodeUtils.nary(new Integer[]{1, 2, 3, 4, 3, 2, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.toArray(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4,3,2,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [2,2,2,2,2]");
        try {
            Node head = LeetCodeUtils.nary(new Integer[]{2, 2, 2, 2, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.toArray(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,2,2,2,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [3,2,3,2,3,2]");
        try {
            Node head = LeetCodeUtils.nary(new Integer[]{3, 2, 3, 2, 3, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.toArray(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,3,2,3,2]");
        System.out.println();
    }
}
