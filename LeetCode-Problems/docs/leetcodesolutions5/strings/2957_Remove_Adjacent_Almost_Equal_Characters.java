import util.*;

class Solution2957_Remove_Adjacent_Almost_Equal_Characters {
    public int removeAlmostEqualCharacters(String word) {
        int ans = 0, n = word.length();
        for (int i = 1; i < n; ++i) {
            if (Math.abs(word.charAt(i) - word.charAt(i - 1)) < 2) {
                ++ans;
                ++i;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2957_Remove_Adjacent_Almost_Equal_Characters _tcSol = new Solution2957_Remove_Adjacent_Almost_Equal_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"aaaaa\"");
        try {
            String word = "aaaaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeAlmostEqualCharacters(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"abddez\"");
        try {
            String word = "abddez";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeAlmostEqualCharacters(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word = \"zyxyxyz\"");
        try {
            String word = "zyxyxyz";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeAlmostEqualCharacters(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}