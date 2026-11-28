package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0860_Lemonade_Change {
    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        for (int v : bills) {
            switch (v) {
                case 5 -> ++five;
                case 10 -> {
                    ++ten;
                    --five;
                }
                case 20 -> {
                    if (ten > 0) {
                        --ten;
                        --five;
                    } else {
                        five -= 3;
                    }
                }
            }
            if (five < 0) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0860_Lemonade_Change _tcSol = new Solution0860_Lemonade_Change();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "bills = [5,5,5,10,20]");
        try {
            int[] bills = new int[]{5, 5, 5, 10, 20};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.lemonadeChange(bills)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "bills = [5,5,10,10,20]");
        try {
            int[] bills = new int[]{5, 5, 10, 10, 20};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.lemonadeChange(bills)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}