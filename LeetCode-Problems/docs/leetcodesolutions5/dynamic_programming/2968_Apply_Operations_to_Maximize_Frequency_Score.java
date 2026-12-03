import util.*;

class Solution2968_Apply_Operations_to_Maximize_Frequency_Score {
    public int maxFrequencyScore(int[] nums, long k) {
        Arrays.sort(nums);
        int n = nums.length;
        long[] s = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            s[i] = s[i - 1] + nums[i - 1];
        }
        int l = 0, r = n;
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            boolean ok = false;

            for (int i = 0; i <= n - mid; i++) {
                int j = i + mid;
                int x = nums[(i + j) / 2];
                long left = ((i + j) / 2 - i) * (long) x - (s[(i + j) / 2] - s[i]);
                long right = (s[j] - s[(i + j) / 2]) - ((j - (i + j) / 2) * (long) x);
                if (left + right <= k) {
                    ok = true;
                    break;
                }
            }

            if (ok) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }

        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2968_Apply_Operations_to_Maximize_Frequency_Score _tcSol = new Solution2968_Apply_Operations_to_Maximize_Frequency_Score();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,6,4], k = 3");
        try {
            int[] nums = new int[]{1, 2, 6, 4};
            long k = 3L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxFrequencyScore(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,4,4,2,4], k = 0");
        try {
            int[] nums = new int[]{1, 4, 4, 2, 4};
            long k = 0L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxFrequencyScore(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}