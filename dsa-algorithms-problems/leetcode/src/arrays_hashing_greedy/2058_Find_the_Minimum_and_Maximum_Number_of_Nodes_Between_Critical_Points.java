package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;
import util.ListNode;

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


class Solution2058_Find_the_Minimum_and_Maximum_Number_of_Nodes_Between_Critical_Points {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] ans = {1 << 30, 0};
        int first = -1, last = -1;
        for (int i = 0; head.next.next != null; head = head.next, ++i) {
            int a = head.val, b = head.next.val, c = head.next.next.val;
            if (b < Math.min(a, c) || b > Math.max(a, c)) {
                if (last == -1) {
                    first = i;
                    last = i;
                } else {
                    ans[0] = Math.min(ans[0], i - last);
                    last = i;
                    ans[1] = Math.max(ans[1], last - first);
                }
            }
        }
        return first == last ? new int[] {-1, -1} : ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2058_Find_the_Minimum_and_Maximum_Number_of_Nodes_Between_Critical_Points _tcSol = new Solution2058_Find_the_Minimum_and_Maximum_Number_of_Nodes_Between_Critical_Points();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "head = [3,1]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{3, 1});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nodesBetweenCriticalPoints(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-1,-1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "head = [5,3,1,2,5,1,2]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{5, 3, 1, 2, 5, 1, 2});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nodesBetweenCriticalPoints(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "head = [1,3,2,2,3,2,2,2,7]");
        try {
            ListNode head = LeetCodeUtils.listNode(new int[]{1, 3, 2, 2, 3, 2, 2, 2, 7});
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nodesBetweenCriticalPoints(head)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,3]");
        System.out.println();
    }
}