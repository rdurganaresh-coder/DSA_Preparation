package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

class Solution0027_Remove_Element {
    public int removeElement(int[] nums, int val) {
        int k = 0;
        for (int x : nums) {
            if (x != val) {
                nums[k++] = x;
            }
        }
        return k;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int removeElement(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0027_Remove_Element (unsupported types (int removeElement(...)))");
        try {
            Solution0027_Remove_Element _tcSol = new Solution0027_Remove_Element();
            Object _res = _tcSol.removeElement(new int[0], 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}