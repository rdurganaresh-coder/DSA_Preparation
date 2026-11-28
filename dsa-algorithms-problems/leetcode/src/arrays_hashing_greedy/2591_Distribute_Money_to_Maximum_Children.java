package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2591_Distribute_Money_to_Maximum_Children {
    public int distMoney(int money, int children) {
        if (money < children) {
            return -1;
        }
        if (money > 8 * children) {
            return children - 1;
        }
        if (money == 8 * children - 4) {
            return children - 2;
        }
        // money-8x >= children-x, x <= (money-children)/7
        return (money - children) / 7;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2591_Distribute_Money_to_Maximum_Children _tcSol = new Solution2591_Distribute_Money_to_Maximum_Children();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "money = 20, children = 3");
        try {
            int money = 20;
            int children = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distMoney(money, children)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "money = 16, children = 2");
        try {
            int money = 16;
            int children = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distMoney(money, children)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}