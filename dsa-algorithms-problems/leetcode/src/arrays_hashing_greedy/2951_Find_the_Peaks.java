package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.List;

class Solution2951_Find_the_Peaks {
    public List<Integer> findPeaks(int[] mountain) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i < mountain.length - 1; ++i) {
            if (mountain[i - 1] < mountain[i] && mountain[i + 1] < mountain[i]) {
                ans.add(i);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2951_Find_the_Peaks _tcSol = new Solution2951_Find_the_Peaks();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "mountain = [2,4,4]");
        try {
            int[] mountain = new int[]{2, 4, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findPeaks(mountain)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "mountain = [1,4,3,8,5]");
        try {
            int[] mountain = new int[]{1, 4, 3, 8, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findPeaks(mountain)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3]");
        System.out.println();
    }
}