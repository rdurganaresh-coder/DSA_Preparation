package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

class Solution0399_Evaluate_Division {
    private Map<String, String> p;
    private Map<String, Double> w;

    public double[] calcEquation(
            List<List<String>> equations, double[] values, List<List<String>> queries) {
        int n = equations.size();
        p = new HashMap<>();
        w = new HashMap<>();
        for (List<String> e : equations) {
            p.put(e.get(0), e.get(0));
            p.put(e.get(1), e.get(1));
            w.put(e.get(0), 1.0);
            w.put(e.get(1), 1.0);
        }
        for (int i = 0; i < n; ++i) {
            List<String> e = equations.get(i);
            String a = e.get(0), b = e.get(1);
            String pa = find(a), pb = find(b);
            if (Objects.equals(pa, pb)) {
                continue;
            }
            p.put(pa, pb);
            w.put(pa, w.get(b) * values[i] / w.get(a));
        }
        int m = queries.size();
        double[] ans = new double[m];
        for (int i = 0; i < m; ++i) {
            String c = queries.get(i).get(0), d = queries.get(i).get(1);
            ans[i] = !p.containsKey(c) || !p.containsKey(d) || !Objects.equals(find(c), find(d))
                ? -1.0
                : w.get(c) / w.get(d);
        }
        return ans;
    }

    private String find(String x) {
        if (!Objects.equals(p.get(x), x)) {
            String origin = p.get(x);
            p.put(x, find(p.get(x)));
            w.put(x, w.get(x) * w.get(origin));
        }
        return p.get(x);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0399_Evaluate_Division _tcSol = new Solution0399_Evaluate_Division();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "equations = [[\"a\",\"b\"],[\"b\",\"c\"]], values = [2.0,3.0], queries = [[\"a\",\"c\"],[\"b\",\"a\"],[\"a\",\"e\"],[\"a\",\"a\"],[\"x\",\"x\"]]");
        try {
            List<List<String>> equations = LeetCodeUtils.list(LeetCodeUtils.list("a", "b"), LeetCodeUtils.list("b", "c"));
            double[] values = new double[]{2.0, 3.0};
            List<List<String>> queries = LeetCodeUtils.list(LeetCodeUtils.list("a", "c"), LeetCodeUtils.list("b", "a"), LeetCodeUtils.list("a", "e"), LeetCodeUtils.list("a", "a"), LeetCodeUtils.list("x", "x"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calcEquation(equations, values, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[6.00000,0.50000,-1.00000,1.00000,-1.00000]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "equations = [[\"a\",\"b\"],[\"b\",\"c\"],[\"bc\",\"cd\"]], values = [1.5,2.5,5.0], queries = [[\"a\",\"c\"],[\"c\",\"b\"],[\"bc\",\"cd\"],[\"cd\",\"bc\"]]");
        try {
            List<List<String>> equations = LeetCodeUtils.list(LeetCodeUtils.list("a", "b"), LeetCodeUtils.list("b", "c"), LeetCodeUtils.list("bc", "cd"));
            double[] values = new double[]{1.5, 2.5, 5.0};
            List<List<String>> queries = LeetCodeUtils.list(LeetCodeUtils.list("a", "c"), LeetCodeUtils.list("c", "b"), LeetCodeUtils.list("bc", "cd"), LeetCodeUtils.list("cd", "bc"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calcEquation(equations, values, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3.75000,0.40000,5.00000,0.20000]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "equations = [[\"a\",\"b\"]], values = [0.5], queries = [[\"a\",\"b\"],[\"b\",\"a\"],[\"a\",\"c\"],[\"x\",\"y\"]]");
        try {
            List<List<String>> equations = LeetCodeUtils.list(LeetCodeUtils.list("a", "b"));
            double[] values = new double[]{0.5};
            List<List<String>> queries = LeetCodeUtils.list(LeetCodeUtils.list("a", "b"), LeetCodeUtils.list("b", "a"), LeetCodeUtils.list("a", "c"), LeetCodeUtils.list("x", "y"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calcEquation(equations, values, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0.50000,2.00000,-1.00000,-1.00000]");
        System.out.println();
    }
}