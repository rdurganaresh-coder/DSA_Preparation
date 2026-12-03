import util.*;

class Solution3282_Reach_End_of_Array_With_Max_Score {
    public long findMaximumScore(List<Integer> nums) {
        long ans = 0;
        int mx = 0;
        for (int i = 0; i + 1 < nums.size(); ++i) {
            mx = Math.max(mx, nums.get(i));
            ans += mx;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3282_Reach_End_of_Array_With_Max_Score _tcSol = new Solution3282_Reach_End_of_Array_With_Max_Score();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,3,1,5]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 3, 1, 5);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaximumScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,3,1,3,2]");
        try {
            List<Integer> nums = LeetCodeUtils.list(4, 3, 1, 3, 2);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaximumScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "16");
        System.out.println();
    }
}
