import util.*;

class Solution3131_Find_the_Integer_Added_to_Array_I {
    public int addedInteger(int[] nums1, int[] nums2) {
        return Arrays.stream(nums2).min().getAsInt() - Arrays.stream(nums1).min().getAsInt();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3131_Find_the_Integer_Added_to_Array_I _tcSol = new Solution3131_Find_the_Integer_Added_to_Array_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums1 = [2,6,4], nums2 = [9,7,5]");
        try {
            int[] nums1 = new int[]{2, 6, 4};
            int[] nums2 = new int[]{9, 7, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addedInteger(nums1, nums2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums1 = [10], nums2 = [5]");
        try {
            int[] nums1 = new int[]{10};
            int[] nums2 = new int[]{5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addedInteger(nums1, nums2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-5");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums1 = [1,1,1,1], nums2 = [1,1,1,1]");
        try {
            int[] nums1 = new int[]{1, 1, 1, 1};
            int[] nums2 = new int[]{1, 1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addedInteger(nums1, nums2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}