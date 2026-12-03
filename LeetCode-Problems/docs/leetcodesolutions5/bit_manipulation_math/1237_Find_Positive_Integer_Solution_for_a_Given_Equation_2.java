/*
 * // This is the custom function interface.
 * // You should not implement it, or speculate about its implementation
 * class CustomFunction {
 *     // Returns f(x, y) for any given positive integers x and y.
 *     // Note that f(x, y) is increasing with respect to both x and y.
 *     // i.e. f(x, y) < f(x + 1, y), f(x, y) < f(x, y + 1)
 *     public int f(int x, int y);
 * };
 */

import util.*;

class Solution1237_Find_Positive_Integer_Solution_for_a_Given_Equation_2 {
    public List<List<Integer>> findSolution(CustomFunction customfunction, int z) {
        List<List<Integer>> ans = new ArrayList<>();
        int x = 1, y = 1000;
        while (x <= 1000 && y > 0) {
            int t = customfunction.f(x, y);
            if (t < z) {
                x++;
            } else if (t > z) {
                y--;
            } else {
                ans.add(Arrays.asList(x++, y--));
            }
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (List<List<Integer>> findSolution(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1237_Find_Positive_Integer_Solution_for_a_Given_Equation_2 (unsupported types (List<List<Integer>> findSolution(...)))");
        try {
            Solution1237_Find_Positive_Integer_Solution_for_a_Given_Equation_2 _tcSol = new Solution1237_Find_Positive_Integer_Solution_for_a_Given_Equation_2();
            Object _res = _tcSol.findSolution(null, 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}