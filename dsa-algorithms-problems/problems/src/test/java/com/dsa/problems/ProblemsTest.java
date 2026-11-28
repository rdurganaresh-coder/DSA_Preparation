package com.dsa.problems;

import com.dsa.problems.arrays.TwoSum;
import com.dsa.problems.dp.ClimbingStairs;
import com.dsa.problems.linkedlist.ReverseLinkedList;
import com.dsa.problems.trees.MaxDepthBinaryTree;
import com.dsa.utils.ListNode;
import com.dsa.utils.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ProblemsTest {
    @Test
    void testTwoSum() {
        assertArrayEquals(new int[]{0, 1}, new TwoSum().solve(new int[]{2, 7, 11, 15}, 9));
    }

    @Test
    void testReverseLinkedList() {
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3)));
        ListNode reversed = new ReverseLinkedList().solve(head);
        assertEquals(3, reversed.val);
        assertEquals(2, reversed.next.val);
        assertEquals(1, reversed.next.next.val);
    }

    @Test
    void testMaxDepthBinaryTree() {
        TreeNode root = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        assertEquals(3, new MaxDepthBinaryTree().solve(root));
    }

    @Test
    void testClimbingStairs() {
        assertEquals(8, new ClimbingStairs().solve(5));
    }
}
