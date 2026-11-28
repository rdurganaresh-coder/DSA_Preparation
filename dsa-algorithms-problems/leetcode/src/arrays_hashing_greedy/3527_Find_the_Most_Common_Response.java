package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.*;

class Solution3527_Find_the_Most_Common_Response {
    public String findCommonResponse(List<List<String>> responses) {
        Map<String, Integer> cnt = new HashMap<>();
        for (var ws : responses) {
            Set<String> s = new HashSet<>();
            for (var w : ws) {
                if (s.add(w)) {
                    cnt.merge(w, 1, Integer::sum);
                }
            }
        }
        String ans = responses.get(0).get(0);
        for (var e : cnt.entrySet()) {
            String w = e.getKey();
            int v = e.getValue();
            if (cnt.get(ans) < v || (cnt.get(ans) == v && w.compareTo(ans) < 0)) {
                ans = w;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3527_Find_the_Most_Common_Response _tcSol = new Solution3527_Find_the_Most_Common_Response();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "responses = [[\"good\",\"ok\",\"good\",\"ok\"],[\"ok\",\"bad\",\"good\",\"ok\",\"ok\"],[\"good\"],[\"bad\"]]");
        try {
            List<List<String>> responses = LeetCodeUtils.list(LeetCodeUtils.list("good", "ok", "good", "ok"), LeetCodeUtils.list("ok", "bad", "good", "ok", "ok"), LeetCodeUtils.list("good"), LeetCodeUtils.list("bad"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findCommonResponse(responses)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"good\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "responses = [[\"good\",\"ok\",\"good\"],[\"ok\",\"bad\"],[\"bad\",\"notsure\"],[\"great\",\"good\"]]");
        try {
            List<List<String>> responses = LeetCodeUtils.list(LeetCodeUtils.list("good", "ok", "good"), LeetCodeUtils.list("ok", "bad"), LeetCodeUtils.list("bad", "notsure"), LeetCodeUtils.list("great", "good"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findCommonResponse(responses)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"bad\"");
        System.out.println();
    }
}