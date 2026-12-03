import util.*;

class Solution1081_Smallest_Subsequence_of_Distinct_Characters_2 {
    public String smallestSubsequence(String s) {
        int n = s.length();
        int[] last = new int[26];
        for (int i = 0; i < n; ++i) {
            last[s.charAt(i) - 'a'] = i;
        }
        Deque<Character> stk = new ArrayDeque<>();
        int mask = 0;
        for (int i = 0; i < n; ++i) {
            char c = s.charAt(i);
            if (((mask >> (c - 'a')) & 1) == 1) {
                continue;
            }
            while (!stk.isEmpty() && stk.peek() > c && last[stk.peek() - 'a'] > i) {
                mask ^= 1 << (stk.pop() - 'a');
            }
            stk.push(c);
            mask |= 1 << (c - 'a');
        }
        StringBuilder ans = new StringBuilder();
        for (char c : stk) {
            ans.append(c);
        }
        return ans.reverse().toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1081_Smallest_Subsequence_of_Distinct_Characters_2 _tcSol = new Solution1081_Smallest_Subsequence_of_Distinct_Characters_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"bcabc\"");
        try {
            String s = "bcabc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestSubsequence(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abc\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"cbacdcbc\"");
        try {
            String s = "cbacdcbc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestSubsequence(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"acdb\"");
        System.out.println();
    }
}