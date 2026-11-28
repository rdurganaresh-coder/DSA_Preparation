package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



import java.math.BigInteger;

class Solution3180_Maximum_Total_Reward_Using_Operations_I_3 {
    public int maxTotalReward(int[] rewardValues) {
        int[] nums = Arrays.stream(rewardValues).distinct().sorted().toArray();
        BigInteger f = BigInteger.ONE;
        for (int v : nums) {
            BigInteger mask = BigInteger.ONE.shiftLeft(v).subtract(BigInteger.ONE);
            BigInteger shifted = f.and(mask).shiftLeft(v);
            f = f.or(shifted);
        }
        return f.bitLength() - 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3180_Maximum_Total_Reward_Using_Operations_I_3 _tcSol = new Solution3180_Maximum_Total_Reward_Using_Operations_I_3();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "rewardValues = [1,1,3,3]");
        try {
            int[] rewardValues = new int[]{1, 1, 3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxTotalReward(rewardValues)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "rewardValues = [1,6,4,3,2]");
        try {
            int[] rewardValues = new int[]{1, 6, 4, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxTotalReward(rewardValues)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();
    }
}
