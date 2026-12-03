import util.*;

class Solution1835_Find_XOR_Sum_of_All_Pairs_Bitwise_AND {
    public int getXORSum(int[] arr1, int[] arr2) {
        int a = 0, b = 0;
        for (int v : arr1) {
            a ^= v;
        }
        for (int v : arr2) {
            b ^= v;
        }
        return a & b;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1835_Find_XOR_Sum_of_All_Pairs_Bitwise_AND _tcSol = new Solution1835_Find_XOR_Sum_of_All_Pairs_Bitwise_AND();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr1 = [1,2,3], arr2 = [6,5]");
        try {
            int[] arr1 = new int[]{1, 2, 3};
            int[] arr2 = new int[]{6, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getXORSum(arr1, arr2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr1 = [12], arr2 = [4]");
        try {
            int[] arr1 = new int[]{12};
            int[] arr2 = new int[]{4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getXORSum(arr1, arr2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}