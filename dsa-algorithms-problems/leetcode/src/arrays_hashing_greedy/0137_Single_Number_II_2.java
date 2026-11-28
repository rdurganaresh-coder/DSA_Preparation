package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0137_Single_Number_II_2 {
    public int singleNumber(int[] nums) {
        int a = 0, b = 0;
        for (int c : nums) {
            int aa = (~a & b & c) | (a & ~b & ~c);
            int bb = ~a & (b ^ c);
            a = aa;
            b = bb;
        }
        return b;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0137_Single_Number_II_2 _tcSol = new Solution0137_Single_Number_II_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,2,3,2]");
        try {
            int[] nums = new int[]{2, 2, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.singleNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,1,0,1,0,1,99]");
        try {
            int[] nums = new int[]{0, 1, 0, 1, 0, 1, 99};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.singleNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "99");
        System.out.println();
    }
}