import util.*;

class Solution1109_Corporate_Flight_Bookings {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] ans = new int[n];
        for (var e : bookings) {
            int first = e[0], last = e[1], seats = e[2];
            ans[first - 1] += seats;
            if (last < n) {
                ans[last] -= seats;
            }
        }
        for (int i = 1; i < n; ++i) {
            ans[i] += ans[i - 1];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1109_Corporate_Flight_Bookings _tcSol = new Solution1109_Corporate_Flight_Bookings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "bookings = [[1,2,10],[2,3,20],[2,5,25]], n = 5");
        try {
            int[][] bookings = new int[][]{new int[]{1, 2, 10}, new int[]{2, 3, 20}, new int[]{2, 5, 25}};
            int n = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.corpFlightBookings(bookings, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[10,55,45,25,25]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "bookings = [[1,2,10],[2,2,15]], n = 2");
        try {
            int[][] bookings = new int[][]{new int[]{1, 2, 10}, new int[]{2, 2, 15}};
            int n = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.corpFlightBookings(bookings, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[10,25]");
        System.out.println();
    }
}