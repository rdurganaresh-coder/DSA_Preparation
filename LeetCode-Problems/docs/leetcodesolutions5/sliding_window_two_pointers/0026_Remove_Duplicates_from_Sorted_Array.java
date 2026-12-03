import util.*;

class Solution0026_Remove_Duplicates_from_Sorted_Array {
    public int removeDuplicates(int[] nums) {
        int k = 0;
        for (int x : nums) {
            if (k == 0 || x != nums[k - 1]) {
                nums[k++] = x;
            }
        }
        return k;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int removeDuplicates(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0026_Remove_Duplicates_from_Sorted_Array (unsupported types (int removeDuplicates(...)))");
        try {
            Solution0026_Remove_Duplicates_from_Sorted_Array _tcSol = new Solution0026_Remove_Duplicates_from_Sorted_Array();
            Object _res = _tcSol.removeDuplicates(new int[0]);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}