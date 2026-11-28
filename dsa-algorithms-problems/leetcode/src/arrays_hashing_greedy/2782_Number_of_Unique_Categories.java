package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;

/**
 * Definition for a category handler.
 * class CategoryHandler {
 *     public CategoryHandler(int[] categories);
 *     public boolean haveSameCategory(int a, int b);
 * };
 */

// 1. Concrete CategoryHandler class matching LeetCode 2782's hidden definition
class CategoryHandler {
    private final int[] categories;

    public CategoryHandler(int[] categories) {
        this.categories = categories;
    }

    public boolean haveSameCategory(int a, int b) {
        return categories[a] == categories[b];
    }
}

class Solution2782_Number_of_Unique_Categories {
    private int[] p;

    public int numberOfCategories(int n, CategoryHandler categoryHandler) {
        p = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
        for (int a = 0; a < n; ++a) {
            for (int b = a + 1; b < n; ++b) {
                if (categoryHandler.haveSameCategory(a, b)) {
                    p[find(a)] = find(b);
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (i == p[i]) {
                ++ans;
            }
        }
        return ans;
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    // ===== Generated test cases (fallback runner: unsupported types (int numberOfCategories(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution2782_Number_of_Unique_Categories (unsupported types (int numberOfCategories(...)))");
        try {
            Solution2782_Number_of_Unique_Categories _tcSol = new Solution2782_Number_of_Unique_Categories();
            Object _res = _tcSol.numberOfCategories(0, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}