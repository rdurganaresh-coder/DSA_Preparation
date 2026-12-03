import util.*;

class Solution3020_Find_the_Maximum_Number_of_Elements_in_Subset {
    public int maximumLength(int[] nums) {
        Map<Long, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge((long) x, 1, Integer::sum);
        }
        Integer t = cnt.remove(1L);
        int ans = t == null ? 0 : t - (t % 2 ^ 1);
        for (long x : cnt.keySet()) {
            t = 0;
            while (cnt.getOrDefault(x, 0) > 1) {
                x = x * x;
                t += 2;
            }
            t += cnt.getOrDefault(x, -1);
            ans = Math.max(ans, t);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3020_Find_the_Maximum_Number_of_Elements_in_Subset _tcSol = new Solution3020_Find_the_Maximum_Number_of_Elements_in_Subset();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,4,1,2,2]");
        try {
            int[] nums = new int[]{5, 4, 1, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumLength(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,3,2,4]");
        try {
            int[] nums = new int[]{1, 3, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumLength(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}