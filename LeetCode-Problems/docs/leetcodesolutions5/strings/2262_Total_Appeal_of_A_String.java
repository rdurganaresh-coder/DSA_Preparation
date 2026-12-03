import util.*;

class Solution2262_Total_Appeal_of_A_String {
    public long appealSum(String s) {
        long ans = 0;
        long t = 0;
        int[] pos = new int[26];
        Arrays.fill(pos, -1);
        for (int i = 0; i < s.length(); ++i) {
            int c = s.charAt(i) - 'a';
            t += i - pos[c];
            ans += t;
            pos[c] = i;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2262_Total_Appeal_of_A_String _tcSol = new Solution2262_Total_Appeal_of_A_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abbca\"");
        try {
            String s = "abbca";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.appealSum(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "28");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"code\"");
        try {
            String s = "code";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.appealSum(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();
    }
}