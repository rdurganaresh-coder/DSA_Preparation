import util.*;

class Solution0668_Kth_Smallest_Number_in_Multiplication_Table {
    public int findKthNumber(int m, int n, int k) {
        int left = 1, right = m * n;
        while (left < right) {
            int mid = (left + right) >>> 1;
            int cnt = 0;
            for (int i = 1; i <= m; ++i) {
                cnt += Math.min(mid / i, n);
            }
            if (cnt >= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0668_Kth_Smallest_Number_in_Multiplication_Table _tcSol = new Solution0668_Kth_Smallest_Number_in_Multiplication_Table();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "m = 3, n = 3, k = 5");
        try {
            int m = 3;
            int n = 3;
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findKthNumber(m, n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "m = 2, n = 3, k = 6");
        try {
            int m = 2;
            int n = 3;
            int k = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findKthNumber(m, n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}