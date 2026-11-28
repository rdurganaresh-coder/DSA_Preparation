package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2418_Sort_the_People {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = names.length;
        Integer[] idx = new Integer[n];
        Arrays.setAll(idx, i -> i);
        Arrays.sort(idx, (i, j) -> heights[j] - heights[i]);
        String[] ans = new String[n];
        for (int i = 0; i < n; ++i) {
            ans[i] = names[idx[i]];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2418_Sort_the_People _tcSol = new Solution2418_Sort_the_People();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "names = [\"Mary\",\"John\",\"Emma\"], heights = [180,165,170]");
        try {
            String[] names = new String[]{"Mary", "John", "Emma"};
            int[] heights = new int[]{180, 165, 170};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortPeople(names, heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"Mary\",\"Emma\",\"John\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "names = [\"Alice\",\"Bob\",\"Bob\"], heights = [155,185,150]");
        try {
            String[] names = new String[]{"Alice", "Bob", "Bob"};
            int[] heights = new int[]{155, 185, 150};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortPeople(names, heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"Bob\",\"Alice\",\"Bob\"]");
        System.out.println();
    }
}