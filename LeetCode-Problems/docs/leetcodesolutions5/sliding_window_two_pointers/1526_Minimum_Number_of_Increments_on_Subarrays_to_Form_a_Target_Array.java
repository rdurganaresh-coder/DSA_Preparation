import util.*;

class Solution1526_Minimum_Number_of_Increments_on_Subarrays_to_Form_a_Target_Array {
    public int minNumberOperations(int[] target) {
        int f = target[0];
        for (int i = 1; i < target.length; ++i) {
            if (target[i] > target[i - 1]) {
                f += target[i] - target[i - 1];
            }
        }
        return f;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1526_Minimum_Number_of_Increments_on_Subarrays_to_Form_a_Target_Array _tcSol = new Solution1526_Minimum_Number_of_Increments_on_Subarrays_to_Form_a_Target_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "target = [1,2,3,2,1]");
        try {
            int[] target = new int[]{1, 2, 3, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minNumberOperations(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "target = [3,1,1,2]");
        try {
            int[] target = new int[]{3, 1, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minNumberOperations(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "target = [3,1,5,4,2]");
        try {
            int[] target = new int[]{3, 1, 5, 4, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minNumberOperations(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}