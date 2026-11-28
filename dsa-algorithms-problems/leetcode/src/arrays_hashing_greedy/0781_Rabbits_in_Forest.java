package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0781_Rabbits_in_Forest {
    public int numRabbits(int[] answers) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : answers) {
            cnt.merge(x, 1, Integer::sum);
        }
        int ans = 0;
        for (var e : cnt.entrySet()) {
            int group = e.getKey() + 1;
            ans += (e.getValue() + group - 1) / group * group;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0781_Rabbits_in_Forest _tcSol = new Solution0781_Rabbits_in_Forest();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "answers = [1,1,2]");
        try {
            int[] answers = new int[]{1, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numRabbits(answers)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "answers = [10,10,10]");
        try {
            int[] answers = new int[]{10, 10, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numRabbits(answers)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();
    }
}
