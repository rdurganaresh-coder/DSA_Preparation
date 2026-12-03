import util.*;

class Solution1356_Sort_Integers_by_The_Number_of_1_Bits {
    public int[] sortByBits(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; ++i) {
            arr[i] += Integer.bitCount(arr[i]) * 100000;
        }
        Arrays.sort(arr);
        for (int i = 0; i < n; ++i) {
            arr[i] %= 100000;
        }
        return arr;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int[] sortByBits(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1356_Sort_Integers_by_The_Number_of_1_Bits (unsupported types (int[] sortByBits(...)))");
        try {
            Solution1356_Sort_Integers_by_The_Number_of_1_Bits _tcSol = new Solution1356_Sort_Integers_by_The_Number_of_1_Bits();
            Object _res = _tcSol.sortByBits(new int[0]);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}