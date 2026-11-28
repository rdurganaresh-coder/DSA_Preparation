package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;


class Solution2235_Add_Two_Integers_2 {
    public int sum(int num1, int num2) {
        while (num2 != 0) {
            int carry = (num1 & num2) << 1;
            num1 ^= num2;
            num2 = carry;
        }
        return num1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2235_Add_Two_Integers_2 _tcSol = new Solution2235_Add_Two_Integers_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num1 = 12, num2 = 5");
        try {
            int num1 = 12;
            int num2 = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sum(num1, num2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "17");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num1 = -10, num2 = 4");
        try {
            int num1 = -10;
            int num2 = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sum(num1, num2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-6");
        System.out.println();
    }
}