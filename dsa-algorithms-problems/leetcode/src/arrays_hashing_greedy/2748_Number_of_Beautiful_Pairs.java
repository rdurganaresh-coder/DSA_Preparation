package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2748_Number_of_Beautiful_Pairs {
    public int countBeautifulPairs(int[] nums) {
        int[] cnt = new int[10];
        int ans = 0;
        for (int x : nums) {
            for (int y = 0; y < 10; ++y) {
                if (cnt[y] > 0 && gcd(x % 10, y) == 1) {
                    ans += cnt[y];
                }
            }
            while (x > 9) {
                x /= 10;
            }
            ++cnt[x];
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2748_Number_of_Beautiful_Pairs _tcSol = new Solution2748_Number_of_Beautiful_Pairs();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,5,1,4]");
        try {
            int[] nums = new int[]{2, 5, 1, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countBeautifulPairs(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [11,21,12]");
        try {
            int[] nums = new int[]{11, 21, 12};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countBeautifulPairs(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}