import util.*;

class Solution0035_Search_Insert_Position_2 {
    public int searchInsert(int[] nums, int target) {
        int i = Arrays.binarySearch(nums, target);
        return i < 0 ? -i - 1 : i;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0035_Search_Insert_Position_2 _tcSol = new Solution0035_Search_Insert_Position_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,3,5,6], target = 5");
        try {
            int[] nums = new int[]{1, 3, 5, 6};
            int target = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.searchInsert(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,3,5,6], target = 2");
        try {
            int[] nums = new int[]{1, 3, 5, 6};
            int target = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.searchInsert(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,3,5,6], target = 7");
        try {
            int[] nums = new int[]{1, 3, 5, 6};
            int target = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.searchInsert(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}