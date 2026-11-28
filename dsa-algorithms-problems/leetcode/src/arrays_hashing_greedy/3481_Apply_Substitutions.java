package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3481_Apply_Substitutions {
    private final Map<String, String> d = new HashMap<>();

    public String applySubstitutions(List<List<String>> replacements, String text) {
        for (List<String> e : replacements) {
            d.put(e.get(0), e.get(1));
        }
        return dfs(text);
    }

    private String dfs(String s) {
        int i = s.indexOf("%");
        if (i == -1) {
            return s;
        }
        int j = s.indexOf("%", i + 1);
        if (j == -1) {
            return s;
        }
        String key = s.substring(i + 1, j);
        String replacement = dfs(d.getOrDefault(key, ""));
        return s.substring(0, i) + replacement + dfs(s.substring(j + 1));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3481_Apply_Substitutions _tcSol = new Solution3481_Apply_Substitutions();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "replacements = [[\"A\",\"abc\"],[\"B\",\"def\"]], text = \"%A%_%B%\"");
        try {
            List<List<String>> replacements = LeetCodeUtils.list(LeetCodeUtils.list("A", "abc"), LeetCodeUtils.list("B", "def"));
            String text = "%A%_%B%";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.applySubstitutions(replacements, text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abc_def\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "replacements = [[\"A\",\"bce\"],[\"B\",\"ace\"],[\"C\",\"abc%B%\"]], text = \"%A%_%B%_%C%\"");
        try {
            List<List<String>> replacements = LeetCodeUtils.list(LeetCodeUtils.list("A", "bce"), LeetCodeUtils.list("B", "ace"), LeetCodeUtils.list("C", "abc%B%"));
            String text = "%A%_%B%_%C%";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.applySubstitutions(replacements, text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"bce_ace_abcace\"");
        System.out.println();
    }
}
