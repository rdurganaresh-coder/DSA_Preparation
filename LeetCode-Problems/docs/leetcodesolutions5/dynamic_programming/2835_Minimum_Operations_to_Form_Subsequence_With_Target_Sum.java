import util.*;

class Solution2835_Minimum_Operations_to_Form_Subsequence_With_Target_Sum {
    public int minOperations(List<Integer> nums, int target) {
        long s = 0;
        int[] cnt = new int[32];
        for (int x : nums) {
            s += x;
            for (int i = 0; i < 32; ++i) {
                if ((x >> i & 1) == 1) {
                    ++cnt[i];
                }
            }
        }
        if (s < target) {
            return -1;
        }
        int i = 0, j = 0;
        int ans = 0;
        while (true) {
            while (i < 32 && (target >> i & 1) == 0) {
                ++i;
            }
            if (i == 32) {
                return ans;
            }
            while (j < i) {
                cnt[j + 1] += cnt[j] / 2;
                cnt[j] %= 2;
                ++j;
            }
            while (cnt[j] == 0) {
                cnt[j] = 1;
                ++j;
            }
            ans += j - i;
            --cnt[j];
            j = i;
            ++i;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2835_Minimum_Operations_to_Form_Subsequence_With_Target_Sum _tcSol = new Solution2835_Minimum_Operations_to_Form_Subsequence_With_Target_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,8], target = 7");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 8);
            int target = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,32,1,2], target = 12");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 32, 1, 2);
            int target = 12;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,32,1], target = 35");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 32, 1);
            int target = 35;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}