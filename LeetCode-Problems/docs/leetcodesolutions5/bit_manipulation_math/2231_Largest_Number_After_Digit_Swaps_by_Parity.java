import util.*;

class Solution2231_Largest_Number_After_Digit_Swaps_by_Parity {
    public int largestInteger(int num) {
        char[] s = String.valueOf(num).toCharArray();
        int[] cnt = new int[10];
        for (char c : s) {
            ++cnt[c - '0'];
        }
        int[] idx = {8, 9};
        int ans = 0;
        for (char c : s) {
            int x = c - '0';
            while (cnt[idx[x & 1]] == 0) {
                idx[x & 1] -= 2;
            }
            ans = ans * 10 + idx[x & 1];
            cnt[idx[x & 1]]--;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2231_Largest_Number_After_Digit_Swaps_by_Parity _tcSol = new Solution2231_Largest_Number_After_Digit_Swaps_by_Parity();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 1234");
        try {
            int num = 1234;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestInteger(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3412");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 65875");
        try {
            int num = 65875;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestInteger(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "87655");
        System.out.println();
    }
}
