import util.*;

class Solution0080_Remove_Duplicates_from_Sorted_Array_II {
    public int removeDuplicates(int[] nums) {
        int k = 0;
        for (int x : nums) {
            if (k < 2 || x != nums[k - 2]) {
                nums[k++] = x;
            }
        }
        return k;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int removeDuplicates(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0080_Remove_Duplicates_from_Sorted_Array_II (unsupported types (int removeDuplicates(...)))");
        try {
            Solution0080_Remove_Duplicates_from_Sorted_Array_II _tcSol = new Solution0080_Remove_Duplicates_from_Sorted_Array_II();
            Object _res = _tcSol.removeDuplicates(new int[0]);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}