package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1952_Three_Divisors {
    public boolean isThree(int n) {
        int cnt = 0;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                ++cnt;
            }
        }
        return cnt == 1;
    }

    // ===== Generated test cases (fallback runner: unsupported types (boolean isThree(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1952_Three_Divisors (unsupported types (boolean isThree(...)))");
        try {
            Solution1952_Three_Divisors _tcSol = new Solution1952_Three_Divisors();
            Object _res = _tcSol.isThree(0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}