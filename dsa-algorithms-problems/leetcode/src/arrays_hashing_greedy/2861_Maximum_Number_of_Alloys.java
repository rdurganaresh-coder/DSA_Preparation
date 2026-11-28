package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution2861_Maximum_Number_of_Alloys {
    int n;
    int budget;
    List<List<Integer>> composition;
    List<Integer> stock;
    List<Integer> cost;

    boolean isValid(long target) {
        for (List<Integer> currMachine : composition) {
            long remain = budget;
            for (int j = 0; j < n && remain >= 0; j++) {
                long need = Math.max(0, currMachine.get(j) * target - stock.get(j));
                remain -= need * cost.get(j);
            }
            if (remain >= 0) {
                return true;
            }
        }
        return false;
    }

    public int maxNumberOfAlloys(int n, int k, int budget, List<List<Integer>> composition,
        List<Integer> stock, List<Integer> cost) {
        this.n = n;
        this.budget = budget;
        this.composition = composition;
        this.stock = stock;
        this.cost = cost;
        int l = -1;
        int r = budget / cost.get(0) + stock.get(0);
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            if (isValid(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2861_Maximum_Number_of_Alloys _tcSol = new Solution2861_Maximum_Number_of_Alloys();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 3, k = 2, budget = 15, composition = [[1,1,1],[1,1,10]], stock = [0,0,0], cost = [1,2,3]");
        try {
            int n = 3;
            int k = 2;
            int budget = 15;
            List<List<Integer>> composition = LeetCodeUtils.list(LeetCodeUtils.list(1, 1, 1), LeetCodeUtils.list(1, 1, 10));
            List<Integer> stock = LeetCodeUtils.list(0, 0, 0);
            List<Integer> cost = LeetCodeUtils.list(1, 2, 3);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxNumberOfAlloys(n, k, budget, composition, stock, cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 3, k = 2, budget = 15, composition = [[1,1,1],[1,1,10]], stock = [0,0,100], cost = [1,2,3]");
        try {
            int n = 3;
            int k = 2;
            int budget = 15;
            List<List<Integer>> composition = LeetCodeUtils.list(LeetCodeUtils.list(1, 1, 1), LeetCodeUtils.list(1, 1, 10));
            List<Integer> stock = LeetCodeUtils.list(0, 0, 100);
            List<Integer> cost = LeetCodeUtils.list(1, 2, 3);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxNumberOfAlloys(n, k, budget, composition, stock, cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 2, k = 3, budget = 10, composition = [[2,1],[1,2],[1,1]], stock = [1,1], cost = [5,5]");
        try {
            int n = 2;
            int k = 3;
            int budget = 10;
            List<List<Integer>> composition = LeetCodeUtils.list(LeetCodeUtils.list(2, 1), LeetCodeUtils.list(1, 2), LeetCodeUtils.list(1, 1));
            List<Integer> stock = LeetCodeUtils.list(1, 1);
            List<Integer> cost = LeetCodeUtils.list(5, 5);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxNumberOfAlloys(n, k, budget, composition, stock, cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}