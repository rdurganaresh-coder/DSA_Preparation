package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1762_Buildings_With_an_Ocean_View {
    public int[] findBuildings(int[] heights) {
        int n = heights.length;
        List<Integer> ans = new ArrayList<>();
        int mx = 0;
        for (int i = heights.length - 1; i >= 0; --i) {
            if (heights[i] > mx) {
                ans.add(i);
                mx = heights[i];
            }
        }
        Collections.reverse(ans);
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1762_Buildings_With_an_Ocean_View _tcSol = new Solution1762_Buildings_With_an_Ocean_View();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "heights = [4,2,3,1]");
        try {
            int[] heights = new int[]{4, 2, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findBuildings(heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,2,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "heights = [4,3,2,1]");
        try {
            int[] heights = new int[]{4, 3, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findBuildings(heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,2,3]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "heights = [1,3,2,4]");
        try {
            int[] heights = new int[]{1, 3, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findBuildings(heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3]");
        System.out.println();
    }
}