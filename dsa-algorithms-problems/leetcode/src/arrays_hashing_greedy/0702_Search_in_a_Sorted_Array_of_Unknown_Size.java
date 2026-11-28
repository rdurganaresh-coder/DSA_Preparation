package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.ArrayReader;
import util.LeetCodeUtils;

/**
 * // This is ArrayReader's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface ArrayReader {
 *     public int get(int index) {}
 * }
 */


class Solution0702_Search_in_a_Sorted_Array_of_Unknown_Size {
    public int search(ArrayReader reader, int target) {
        int r = 1;
        while (reader.get(r) < target) {
            r <<= 1;
        }
        int l = r >> 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (reader.get(mid) >= target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return reader.get(l) == target ? l : -1;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int search(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0702_Search_in_a_Sorted_Array_of_Unknown_Size (unsupported types (int search(...)))");
        try {
            Solution0702_Search_in_a_Sorted_Array_of_Unknown_Size _tcSol = new Solution0702_Search_in_a_Sorted_Array_of_Unknown_Size();
            Object _res = _tcSol.search(null, 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}