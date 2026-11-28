package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2483_Minimum_Penalty_for_a_Shop {
    public int bestClosingTime(String customers) {
        int n = customers.length();
        int ans = 0, cost = 0;
        for (int i = 0; i < n; i++) {
            if (customers.charAt(i) == 'Y') {
                cost++;
            }
        }
        int mn = cost;
        for (int j = 1; j <= n; j++) {
            cost += customers.charAt(j - 1) == 'N' ? 1 : -1;
            if (cost < mn) {
                ans = j;
                mn = cost;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2483_Minimum_Penalty_for_a_Shop _tcSol = new Solution2483_Minimum_Penalty_for_a_Shop();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "customers = \"YYNY\"");
        try {
            String customers = "YYNY";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.bestClosingTime(customers)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "customers = \"NNNNN\"");
        try {
            String customers = "NNNNN";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.bestClosingTime(customers)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "customers = \"YYYY\"");
        try {
            String customers = "YYYY";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.bestClosingTime(customers)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}
