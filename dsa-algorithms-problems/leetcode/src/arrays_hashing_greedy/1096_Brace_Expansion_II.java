package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1096_Brace_Expansion_II {
    private TreeSet<String> s = new TreeSet<>();

    public List<String> braceExpansionII(String expression) {
        dfs(expression);
        return new ArrayList<>(s);
    }

    private void dfs(String exp) {
        int j = exp.indexOf('}');
        if (j == -1) {
            s.add(exp);
            return;
        }
        int i = exp.lastIndexOf('{', j);
        String a = exp.substring(0, i);
        String c = exp.substring(j + 1);
        for (String b : exp.substring(i + 1, j).split(",")) {
            dfs(a + b + c);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1096_Brace_Expansion_II _tcSol = new Solution1096_Brace_Expansion_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "expression = \"{a,b}{c,{d,e}}\"");
        try {
            String expression = "{a,b}{c,{d,e}}";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.braceExpansionII(expression)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"ac\",\"ad\",\"ae\",\"bc\",\"bd\",\"be\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "expression = \"{{a,z},a{b,c},{ab,z}}\"");
        try {
            String expression = "{{a,z},a{b,c},{ab,z}}";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.braceExpansionII(expression)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"a\",\"ab\",\"ac\",\"z\"]");
        System.out.println();
    }
}