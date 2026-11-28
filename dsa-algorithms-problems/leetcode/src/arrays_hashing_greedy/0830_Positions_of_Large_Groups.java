package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0830_Positions_of_Large_Groups {
    public List<List<Integer>> largeGroupPositions(String s) {
        int n = s.length();
        int i = 0;
        List<List<Integer>> ans = new ArrayList<>();
        while (i < n) {
            int j = i;
            while (j < n && s.charAt(j) == s.charAt(i)) {
                ++j;
            }
            if (j - i >= 3) {
                ans.add(List.of(i, j - 1));
            }
            i = j;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0830_Positions_of_Large_Groups _tcSol = new Solution0830_Positions_of_Large_Groups();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abbxxxxzzy\"");
        try {
            String s = "abbxxxxzzy";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largeGroupPositions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[3,6]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abc\"");
        try {
            String s = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largeGroupPositions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"abcdddeeeeaabbbcd\"");
        try {
            String s = "abcdddeeeeaabbbcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largeGroupPositions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[3,5],[6,9],[12,14]]");
        System.out.println();
    }
}
