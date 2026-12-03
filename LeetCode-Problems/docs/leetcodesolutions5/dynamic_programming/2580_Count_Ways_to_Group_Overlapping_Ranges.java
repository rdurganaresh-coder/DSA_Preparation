import util.*;

class Solution2580_Count_Ways_to_Group_Overlapping_Ranges {
    public int countWays(int[][] ranges) {
        Arrays.sort(ranges, (a, b) -> a[0] - b[0]);
        int cnt = 0, mx = -1;
        for (int[] e : ranges) {
            if (e[0] > mx) {
                ++cnt;
            }
            mx = Math.max(mx, e[1]);
        }
        return qpow(2, cnt, (int) 1e9 + 7);
    }

    private int qpow(long a, int n, int mod) {
        long ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % mod;
            }
            a = a * a % mod;
        }
        return (int) ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2580_Count_Ways_to_Group_Overlapping_Ranges _tcSol = new Solution2580_Count_Ways_to_Group_Overlapping_Ranges();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "ranges = [[6,10],[5,15]]");
        try {
            int[][] ranges = new int[][]{new int[]{6, 10}, new int[]{5, 15}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countWays(ranges)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "ranges = [[1,3],[10,20],[2,5],[4,8]]");
        try {
            int[][] ranges = new int[][]{new int[]{1, 3}, new int[]{10, 20}, new int[]{2, 5}, new int[]{4, 8}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countWays(ranges)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}