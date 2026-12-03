import util.*;

class Solution2860_Happy_Students {
    public int countWays(List<Integer> nums) {
        Collections.sort(nums);
        int n = nums.size();
        int ans = 0;
        for (int i = 0; i <= n; i++) {
            if ((i == 0 || nums.get(i - 1) < i) && (i == n || nums.get(i) > i)) {
                ans++;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2860_Happy_Students _tcSol = new Solution2860_Happy_Students();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,1]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 1);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countWays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [6,0,3,3,6,7,2,7]");
        try {
            List<Integer> nums = LeetCodeUtils.list(6, 0, 3, 3, 6, 7, 2, 7);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countWays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}