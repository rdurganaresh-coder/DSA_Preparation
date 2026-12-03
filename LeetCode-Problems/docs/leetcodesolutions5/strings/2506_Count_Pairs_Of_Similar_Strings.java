import util.*;

class Solution2506_Count_Pairs_Of_Similar_Strings {
    public int similarPairs(String[] words) {
        int ans = 0;
        Map<Integer, Integer> cnt = new HashMap<>();
        for (var s : words) {
            int x = 0;
            for (char c : s.toCharArray()) {
                x |= 1 << (c - 'a');
            }
            ans += cnt.merge(x, 1, Integer::sum) - 1;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2506_Count_Pairs_Of_Similar_Strings _tcSol = new Solution2506_Count_Pairs_Of_Similar_Strings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "words = [\"aba\",\"aabb\",\"abcd\",\"bac\",\"aabc\"]");
        try {
            String[] words = new String[]{"aba", "aabb", "abcd", "bac", "aabc"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.similarPairs(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "words = [\"aabb\",\"ab\",\"ba\"]");
        try {
            String[] words = new String[]{"aabb", "ab", "ba"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.similarPairs(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "words = [\"nba\",\"cba\",\"dba\"]");
        try {
            String[] words = new String[]{"nba", "cba", "dba"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.similarPairs(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
