package com.dsa.algo;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class QuickSortTest {
    @Test
    void testQuickSort() {
        int[] arr = {5, 1, 9, 3, 7};
        QuickSort.sort(arr);
        assertArrayEquals(new int[]{1, 3, 5, 7, 9}, arr);
    }
}
