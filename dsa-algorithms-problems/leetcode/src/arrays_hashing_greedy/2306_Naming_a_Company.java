package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2306_Naming_a_Company {
    public long distinctNames(String[] ideas) {
        Set<String> s = new HashSet<>();
        for (String v : ideas) {
            s.add(v);
        }
        int[][] f = new int[26][26];
        for (String v : ideas) {
            char[] t = v.toCharArray();
            int i = t[0] - 'a';
            for (int j = 0; j < 26; ++j) {
                t[0] = (char) (j + 'a');
                if (!s.contains(String.valueOf(t))) {
                    ++f[i][j];
                }
            }
        }
        long ans = 0;
        for (String v : ideas) {
            char[] t = v.toCharArray();
            int i = t[0] - 'a';
            for (int j = 0; j < 26; ++j) {
                t[0] = (char) (j + 'a');
                if (!s.contains(String.valueOf(t))) {
                    ans += f[j][i];
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2306_Naming_a_Company _tcSol = new Solution2306_Naming_a_Company();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "ideas = [\"coffee\",\"donuts\",\"time\",\"toffee\"]");
        try {
            String[] ideas = new String[]{"coffee", "donuts", "time", "toffee"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distinctNames(ideas)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "ideas = [\"lack\",\"back\"]");
        try {
            String[] ideas = new String[]{"lack", "back"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distinctNames(ideas)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}