import util.*;

class Solution3223_Minimum_Length_of_String_After_Operations {
    public int minimumLength(String s) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        int ans = 0;
        for (int x : cnt) {
            if (x > 0) {
                ans += x % 2 == 1 ? 1 : 2;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3223_Minimum_Length_of_String_After_Operations _tcSol = new Solution3223_Minimum_Length_of_String_After_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abaacbcbb\"");
        try {
            String s = "abaacbcbb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aa\"");
        try {
            String s = "aa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}