import util.*;

class Solution2185_Counting_Words_With_a_Given_Prefix {
    public int prefixCount(String[] words, String pref) {
        int ans = 0;
        for (String w : words) {
            if (w.startsWith(pref)) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2185_Counting_Words_With_a_Given_Prefix _tcSol = new Solution2185_Counting_Words_With_a_Given_Prefix();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "words = [\"pay\",\"attention\",\"practice\",\"attend\"], pref = \"at\"");
        try {
            String[] words = new String[]{"pay", "attention", "practice", "attend"};
            String pref = "at";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.prefixCount(words, pref)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "words = [\"leetcode\",\"win\",\"loops\",\"success\"], pref = \"code\"");
        try {
            String[] words = new String[]{"leetcode", "win", "loops", "success"};
            String pref = "code";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.prefixCount(words, pref)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}