package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.BigArray;
import util.LeetCodeUtils;

/**
 * Definition for BigArray.
 * class BigArray {
 *     public BigArray(int[] elements);
 *     public int at(long index);
 *     public long size();
 * }
 */


class Solution2936_Number_of_Equal_Numbers_Blocks_2 {
    public int countBlocks(BigArray nums) {
        return f(nums, 0, nums.size() - 1);
    }

    private int f(BigArray nums, long l, long r) {
        if (nums.at(l) == nums.at(r)) {
            return 1;
        }
        long mid = (l + r) >> 1;
        int a = f(nums, l, mid);
        int b = f(nums, mid + 1, r);
        return a + b - (nums.at(mid) == nums.at(mid + 1) ? 1 : 0);
    }

    // ===== Generated test cases (fallback runner: unsupported types (int countBlocks(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution2936_Number_of_Equal_Numbers_Blocks_2 (unsupported types (int countBlocks(...)))");
        try {
            Solution2936_Number_of_Equal_Numbers_Blocks_2 _tcSol = new Solution2936_Number_of_Equal_Numbers_Blocks_2();
            Object _res = _tcSol.countBlocks(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}