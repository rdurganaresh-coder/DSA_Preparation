package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1390_Four_Divisors {
    public int sumFourDivisors(int[] nums) {
        int ans = 0;
        for (int x : nums) {
            ans += f(x);
        }
        return ans;
    }

    private int f(int x) {
        int cnt = 2, s = x + 1;
        for (int i = 2; i <= x / i; ++i) {
            if (x % i == 0) {
                ++cnt;
                s += i;
                if (i * i != x) {
                    ++cnt;
                    s += x / i;
                }
            }
        }
        return cnt == 4 ? s : 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1390_Four_Divisors _tcSol = new Solution1390_Four_Divisors();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [21,4,7]");
        try {
            int[] nums = new int[]{21, 4, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumFourDivisors(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "32");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [21,21]");
        try {
            int[] nums = new int[]{21, 21};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumFourDivisors(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "64");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,3,4,5]");
        try {
            int[] nums = new int[]{1, 2, 3, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumFourDivisors(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}