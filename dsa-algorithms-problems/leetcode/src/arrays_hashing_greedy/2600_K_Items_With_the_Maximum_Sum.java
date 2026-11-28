package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2600_K_Items_With_the_Maximum_Sum {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
        if (numOnes >= k) {
            return k;
        }
        if (numZeros >= k - numOnes) {
            return numOnes;
        }
        return numOnes - (k - numOnes - numZeros);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2600_K_Items_With_the_Maximum_Sum _tcSol = new Solution2600_K_Items_With_the_Maximum_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "numOnes = 3, numZeros = 2, numNegOnes = 0, k = 2");
        try {
            int numOnes = 3;
            int numZeros = 2;
            int numNegOnes = 0;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kItemsWithMaximumSum(numOnes, numZeros, numNegOnes, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "numOnes = 3, numZeros = 2, numNegOnes = 0, k = 4");
        try {
            int numOnes = 3;
            int numZeros = 2;
            int numNegOnes = 0;
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kItemsWithMaximumSum(numOnes, numZeros, numNegOnes, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}