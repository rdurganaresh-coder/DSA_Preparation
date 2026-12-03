import util.*;

class Solution3513_Number_of_Unique_XOR_Triplets_I {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
        return n <= 2 ? n : 1 << (32 - Integer.numberOfLeadingZeros(n));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3513_Number_of_Unique_XOR_Triplets_I _tcSol = new Solution3513_Number_of_Unique_XOR_Triplets_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2]");
        try {
            int[] nums = new int[]{1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.uniqueXorTriplets(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,1,2]");
        try {
            int[] nums = new int[]{3, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.uniqueXorTriplets(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}