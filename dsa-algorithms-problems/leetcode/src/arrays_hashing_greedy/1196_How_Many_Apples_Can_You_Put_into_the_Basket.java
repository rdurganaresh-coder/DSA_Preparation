package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1196_How_Many_Apples_Can_You_Put_into_the_Basket {
    public int maxNumberOfApples(int[] weight) {
        Arrays.sort(weight);
        int s = 0;
        for (int i = 0; i < weight.length; ++i) {
            s += weight[i];
            if (s > 5000) {
                return i;
            }
        }
        return weight.length;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1196_How_Many_Apples_Can_You_Put_into_the_Basket _tcSol = new Solution1196_How_Many_Apples_Can_You_Put_into_the_Basket();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "weight = [100,200,150,1000]");
        try {
            int[] weight = new int[]{100, 200, 150, 1000};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxNumberOfApples(weight)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "weight = [900,950,800,1000,700,800]");
        try {
            int[] weight = new int[]{900, 950, 800, 1000, 700, 800};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxNumberOfApples(weight)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}