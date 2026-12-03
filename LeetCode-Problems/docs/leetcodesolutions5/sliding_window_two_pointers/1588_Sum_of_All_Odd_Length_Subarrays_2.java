import util.*;

class Solution1588_Sum_of_All_Odd_Length_Subarrays_2 {
    public int sumOddLengthSubarrays(int[] arr) {
        int ans = arr[0], f = arr[0], g = 0;
        for (int i = 1; i < arr.length; ++i) {
            int ff = g + arr[i] * (i / 2 + 1);
            int gg = f + arr[i] * ((i + 1) / 2);
            f = ff;
            g = gg;
            ans += f;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1588_Sum_of_All_Odd_Length_Subarrays_2 _tcSol = new Solution1588_Sum_of_All_Odd_Length_Subarrays_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [1,4,2,5,3]");
        try {
            int[] arr = new int[]{1, 4, 2, 5, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOddLengthSubarrays(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "58");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [1,2]");
        try {
            int[] arr = new int[]{1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOddLengthSubarrays(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "arr = [10,11,12]");
        try {
            int[] arr = new int[]{10, 11, 12};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOddLengthSubarrays(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "66");
        System.out.println();
    }
}
