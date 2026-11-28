package com.dsa.ds;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SinglyLinkedListTest {
    @Test
    void testAddAndSize() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.addFirst(10);
        list.addFirst(20);
        assertEquals(2, list.size());
        assertEquals(20, list.getFirst());
    }
}
