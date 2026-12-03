/*
// Definition for a Node.
import util.*;

class Node {
    public int val;
    public Node prev;
    public Node next;
};
*/

class Solution3294_Convert_Doubly_Linked_List_to_Array_II {
    public int[] toArray(Node node) {
        while (node != null && node.prev != null) {
            node = node.prev;
        }
        var ans = new ArrayList<Integer>();
        for (; node != null; node = node.next) {
            ans.add(node.val);
        }
        return ans.stream().mapToInt(i -> i).toArray();
    }

    // ===== Generated test cases (fallback runner: unsupported types (int[] toArray(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution3294_Convert_Doubly_Linked_List_to_Array_II (unsupported types (int[] toArray(...)))");
        try {
            Solution3294_Convert_Doubly_Linked_List_to_Array_II _tcSol = new Solution3294_Convert_Doubly_Linked_List_to_Array_II();
            Object _res = _tcSol.toArray(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
