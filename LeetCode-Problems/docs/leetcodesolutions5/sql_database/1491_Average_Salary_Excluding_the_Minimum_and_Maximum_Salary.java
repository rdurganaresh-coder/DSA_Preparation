import util.*;

class Solution1491_Average_Salary_Excluding_the_Minimum_and_Maximum_Salary {
    public double average(int[] salary) {
        int s = 0;
        int mi = 10000000, mx = 0;
        for (int v : salary) {
            mi = Math.min(mi, v);
            mx = Math.max(mx, v);
            s += v;
        }
        s -= (mi + mx);
        return s * 1.0 / (salary.length - 2);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1491_Average_Salary_Excluding_the_Minimum_and_Maximum_Salary _tcSol = new Solution1491_Average_Salary_Excluding_the_Minimum_and_Maximum_Salary();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "salary = [4000,3000,1000,2000]");
        try {
            int[] salary = new int[]{4000, 3000, 1000, 2000};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.average(salary)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2500.00000");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "salary = [1000,2000,3000]");
        try {
            int[] salary = new int[]{1000, 2000, 3000};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.average(salary)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2000.00000");
        System.out.println();
    }
}