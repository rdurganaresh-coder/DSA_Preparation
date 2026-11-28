package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2979_Most_Expensive_Item_That_Can_Not_Be_Bought {
    public int mostExpensiveItem(int primeOne, int primeTwo) {
        return primeOne * primeTwo - primeOne - primeTwo;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2979_Most_Expensive_Item_That_Can_Not_Be_Bought _tcSol = new Solution2979_Most_Expensive_Item_That_Can_Not_Be_Bought();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "primeOne = 2, primeTwo = 5");
        try {
            int primeOne = 2;
            int primeTwo = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostExpensiveItem(primeOne, primeTwo)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "primeOne = 5, primeTwo = 7");
        try {
            int primeOne = 5;
            int primeTwo = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostExpensiveItem(primeOne, primeTwo)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "23");
        System.out.println();
    }
}