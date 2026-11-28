package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1952_Three_Divisors_2 {
    public boolean isThree(int n) {
        int cnt = 0;
        for (int i = 1; i <= n / i; ++i) {
            if (n % i == 0) {
                cnt += n / i == i ? 1 : 2;
            }
        }
        return cnt == 3;
    }

    // ===== Generated test cases (fallback runner: unsupported types (boolean isThree(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1952_Three_Divisors_2 (unsupported types (boolean isThree(...)))");
        try {
            Solution1952_Three_Divisors_2 _tcSol = new Solution1952_Three_Divisors_2();
            Object _res = _tcSol.isThree(0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}