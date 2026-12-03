import util.*;

class Solution0524_Longest_Word_in_Dictionary_through_Deleting {
    public String findLongestWord(String s, List<String> dictionary) {
        String ans = "";
        for (String t : dictionary) {
            int a = ans.length(), b = t.length();
            if (check(t, s) && (a < b || (a == b && t.compareTo(ans) < 0))) {
                ans = t;
            }
        }
        return ans;
    }

    private boolean check(String s, String t) {
        int m = s.length(), n = t.length();
        int i = 0;
        for (int j = 0; i < m && j < n; ++j) {
            if (s.charAt(i) == t.charAt(j)) {
                ++i;
            }
        }
        return i == m;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0524_Longest_Word_in_Dictionary_through_Deleting _tcSol = new Solution0524_Longest_Word_in_Dictionary_through_Deleting();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abpcplea\", dictionary = [\"ale\",\"apple\",\"monkey\",\"plea\"]");
        try {
            String s = "abpcplea";
            List<String> dictionary = LeetCodeUtils.list("ale", "apple", "monkey", "plea");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLongestWord(s, dictionary)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"apple\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abpcplea\", dictionary = [\"a\",\"b\",\"c\"]");
        try {
            String s = "abpcplea";
            List<String> dictionary = LeetCodeUtils.list("a", "b", "c");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLongestWord(s, dictionary)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"a\"");
        System.out.println();
    }
}