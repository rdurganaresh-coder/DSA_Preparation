package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3285_Find_Indices_of_Stable_Mountains {
    public List<Integer> stableMountains(int[] height, int threshold) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i < height.length; ++i) {
            if (height[i - 1] > threshold) {
                ans.add(i);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3285_Find_Indices_of_Stable_Mountains _tcSol = new Solution3285_Find_Indices_of_Stable_Mountains();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "height = [1,2,3,4,5], threshold = 2");
        try {
            int[] height = new int[]{1, 2, 3, 4, 5};
            int threshold = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stableMountains(height, threshold)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "height = [10,1,10,1,10], threshold = 3");
        try {
            int[] height = new int[]{10, 1, 10, 1, 10};
            int threshold = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stableMountains(height, threshold)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "height = [10,1,10,1,10], threshold = 10");
        try {
            int[] height = new int[]{10, 1, 10, 1, 10};
            int threshold = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stableMountains(height, threshold)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}
