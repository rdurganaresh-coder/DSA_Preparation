package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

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


class Solution2936_Number_of_Equal_Numbers_Blocks {
    public int countBlocks(BigArray nums) {
        int ans = 0;
        for (long i = 0, n = nums.size(); i < n; ++ans) {
            i = search(nums, i, n);
        }
        return ans;
    }

    private long search(BigArray nums, long l, long n) {
        long r = n;
        int x = nums.at(l);
        while (l < r) {
            long mid = (l + r) >> 1;
            if (nums.at(mid) != x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int countBlocks(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution2936_Number_of_Equal_Numbers_Blocks (unsupported types (int countBlocks(...)))");
        try {
            Solution2936_Number_of_Equal_Numbers_Blocks _tcSol = new Solution2936_Number_of_Equal_Numbers_Blocks();
            Object _res = _tcSol.countBlocks(null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}