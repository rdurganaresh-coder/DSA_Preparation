package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;

/**
 * Definition for polynomial singly-linked list.
 * class PolyNode {
 *     int coefficient, power;
 *     PolyNode next = null;

 *     PolyNode() {}
 *     PolyNode(int x, int y) { this.coefficient = x; this.power = y; }
 *     PolyNode(int x, int y, PolyNode next) { this.coefficient = x; this.power = y; this.next =


 next; }
 * }
 */


// 1. Concrete PolyNode class with toString() and a helper builder for test cases
class PolyNode {
    int coefficient, power;
    PolyNode next = null;

    PolyNode() {}
    PolyNode(int x, int y) { this.coefficient = x; this.power = y; }
    PolyNode(int x, int y, PolyNode next) { this.coefficient = x; this.power = y; this.next = next; }

    public static PolyNode fromArray(int[][] terms) {
        PolyNode dummy = new PolyNode();
        PolyNode curr = dummy;
        for (int[] t : terms) {
            curr.next = new PolyNode(t[0], t[1]);
            curr = curr.next;
        }
        return dummy.next;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        PolyNode curr = this;
        while (curr != null) {
            sb.append("[").append(curr.coefficient).append(",").append(curr.power).append("]");
            if (curr.next != null) sb.append(",");
            curr = curr.next;
        }
        sb.append("]");
        return sb.toString();
    }
}

class Solution1634_Add_Two_Polynomials_Represented_as_Linked_Lists {
    public PolyNode addPoly(PolyNode poly1, PolyNode poly2) {
        PolyNode dummy = new PolyNode();
        PolyNode curr = dummy;
        while (poly1 != null && poly2 != null) {
            if (poly1.power > poly2.power) {
                curr.next = poly1;
                poly1 = poly1.next;
                curr = curr.next;
            } else if (poly1.power < poly2.power) {
                curr.next = poly2;
                poly2 = poly2.next;
                curr = curr.next;
            } else {
                int c = poly1.coefficient + poly2.coefficient;
                if (c != 0) {
                    curr.next = new PolyNode(c, poly1.power);
                    curr = curr.next;
                }
                poly1 = poly1.next;
                poly2 = poly2.next;
            }
        }
        if (poly1 == null) {
            curr.next = poly2;
        }
        if (poly2 == null) {
            curr.next = poly1;
        }
        return dummy.next;
    }

    // ===== Generated test cases (fallback runner: unsupported types (PolyNode addPoly(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1634_Add_Two_Polynomials_Represented_as_Linked_Lists (unsupported types (PolyNode addPoly(...)))");
        try {
            Solution1634_Add_Two_Polynomials_Represented_as_Linked_Lists _tcSol = new Solution1634_Add_Two_Polynomials_Represented_as_Linked_Lists();
            Object _res = _tcSol.addPoly(null, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}