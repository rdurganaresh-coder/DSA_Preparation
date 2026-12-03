import util.*;

class Solution1460_Make_Two_Arrays_Equal_by_Reversing_Subarrays_2 {
    public boolean canBeEqual(int[] target, int[] arr) {
        int[] cnt1 = new int[1001];
        int[] cnt2 = new int[1001];
        for (int v : target) {
            ++cnt1[v];
        }
        for (int v : arr) {
            ++cnt2[v];
        }
        return Arrays.equals(cnt1, cnt2);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1460_Make_Two_Arrays_Equal_by_Reversing_Subarrays_2 _tcSol = new Solution1460_Make_Two_Arrays_Equal_by_Reversing_Subarrays_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "target = [1,2,3,4], arr = [2,4,1,3]");
        try {
            int[] target = new int[]{1, 2, 3, 4};
            int[] arr = new int[]{2, 4, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canBeEqual(target, arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "target = [7], arr = [7]");
        try {
            int[] target = new int[]{7};
            int[] arr = new int[]{7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canBeEqual(target, arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "target = [3,7,9], arr = [3,7,11]");
        try {
            int[] target = new int[]{3, 7, 9};
            int[] arr = new int[]{3, 7, 11};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canBeEqual(target, arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}