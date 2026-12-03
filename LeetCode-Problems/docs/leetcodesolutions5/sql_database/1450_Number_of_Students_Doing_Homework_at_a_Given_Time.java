import util.*;

class Solution1450_Number_of_Students_Doing_Homework_at_a_Given_Time {
    public int busyStudent(int[] startTime, int[] endTime, int queryTime) {
        int ans = 0;
        for (int i = 0; i < startTime.length; ++i) {
            if (startTime[i] <= queryTime && queryTime <= endTime[i]) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1450_Number_of_Students_Doing_Homework_at_a_Given_Time _tcSol = new Solution1450_Number_of_Students_Doing_Homework_at_a_Given_Time();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "startTime = [1,2,3], endTime = [3,2,7], queryTime = 4");
        try {
            int[] startTime = new int[]{1, 2, 3};
            int[] endTime = new int[]{3, 2, 7};
            int queryTime = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.busyStudent(startTime, endTime, queryTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "startTime = [4], endTime = [4], queryTime = 4");
        try {
            int[] startTime = new int[]{4};
            int[] endTime = new int[]{4};
            int queryTime = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.busyStudent(startTime, endTime, queryTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}