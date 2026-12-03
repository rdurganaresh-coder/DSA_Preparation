import util.*;

class Solution2712_Minimum_Cost_to_Make_All_Characters_Equal {
    public long minimumCost(String s) {
        long ans = 0;
        int n = s.length();
        for (int i = 1; i < n; ++i) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                ans += Math.min(i, n - i);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2712_Minimum_Cost_to_Make_All_Characters_Equal _tcSol = new Solution2712_Minimum_Cost_to_Make_All_Characters_Equal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"0011\"");
        try {
            String s = "0011";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumCost(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"010101\"");
        try {
            String s = "010101";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumCost(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();
    }
}