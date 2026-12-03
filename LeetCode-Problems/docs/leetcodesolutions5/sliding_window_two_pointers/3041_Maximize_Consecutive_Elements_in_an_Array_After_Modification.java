import util.*;

class Solution3041_Maximize_Consecutive_Elements_in_an_Array_After_Modification {
    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        int ans = 1, prev = Integer.MIN_VALUE;
        int f0 = 1, f1 = 1;
        for (int x : nums) {
            if (x == prev) {
                f1 = f0 + 1;
            } else if (x == prev + 1) {
                ++f0;
                ++f1;
            } else if (x == prev + 2) {
                f0 = f1 + 1;
                f1 = 1;
            } else {
                f0 = 1;
                f1 = 1;
            }
            ans = Math.max(ans, Math.max(f0, f1));
            prev = x;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3041_Maximize_Consecutive_Elements_in_an_Array_After_Modification _tcSol = new Solution3041_Maximize_Consecutive_Elements_in_an_Array_After_Modification();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,1,5,1,1]");
        try {
            int[] nums = new int[]{2, 1, 5, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSelectedElements(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,4,7,10]");
        try {
            int[] nums = new int[]{1, 4, 7, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxSelectedElements(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
