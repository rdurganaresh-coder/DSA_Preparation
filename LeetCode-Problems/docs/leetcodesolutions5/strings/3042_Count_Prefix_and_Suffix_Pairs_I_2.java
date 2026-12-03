import util.*;

class Node3042_2 {
    Map<Integer, Node3042_2> children = new HashMap<>();
    int cnt;
}

class Solution3042_Count_Prefix_and_Suffix_Pairs_I_2 {
    public int countPrefixSuffixPairs(String[] words) {
        int ans = 0;
        Node3042_2 trie = new Node3042_2();
        for (String s : words) {
            Node3042_2 node = trie;
            int m = s.length();
            for (int i = 0; i < m; ++i) {
                int p = s.charAt(i) * 32 + s.charAt(m - i - 1);
                node.children.putIfAbsent(p, new Node3042_2());
                node = node.children.get(p);
                ans += node.cnt;
            }
            ++node.cnt;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3042_Count_Prefix_and_Suffix_Pairs_I_2 _tcSol = new Solution3042_Count_Prefix_and_Suffix_Pairs_I_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "words = [\"a\",\"aba\",\"ababa\",\"aa\"]");
        try {
            String[] words = new String[]{"a", "aba", "ababa", "aa"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPrefixSuffixPairs(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "words = [\"pa\",\"papa\",\"ma\",\"mama\"]");
        try {
            String[] words = new String[]{"pa", "papa", "ma", "mama"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPrefixSuffixPairs(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "words = [\"abab\",\"ab\"]");
        try {
            String[] words = new String[]{"abab", "ab"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPrefixSuffixPairs(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}