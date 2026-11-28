package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1017_Convert_to_Base_2 {
    public String baseNeg2(int n) {
        if (n == 0) {
            return "0";
        }
        int k = 1;
        StringBuilder ans = new StringBuilder();
        while (n != 0) {
            if (n % 2 != 0) {
                ans.append(1);
                n -= k;
            } else {
                ans.append(0);
            }
            k *= -1;
            n /= 2;
        }
        return ans.reverse().toString();
    }

    // ===== Generated test cases (fallback runner: unsupported types (String baseNeg2(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1017_Convert_to_Base_2 (unsupported types (String baseNeg2(...)))");
        try {
            Solution1017_Convert_to_Base_2 _tcSol = new Solution1017_Convert_to_Base_2();
            Object _res = _tcSol.baseNeg2(0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}