import util.*;

class Solution2571_Minimum_Operations_to_Reduce_an_Integer_to_0 {
    public int minOperations(int n) {
        int ans = 0, cnt = 0;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ++cnt;
            } else if (cnt > 0) {
                ++ans;
                cnt = cnt == 1 ? 0 : 1;
            }
        }
        ans += cnt == 1 ? 1 : 0;
        ans += cnt > 1 ? 2 : 0;
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2571_Minimum_Operations_to_Reduce_an_Integer_to_0 _tcSol = new Solution2571_Minimum_Operations_to_Reduce_an_Integer_to_0();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 39");
        try {
            int n = 39;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 54");
        try {
            int n = 54;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}