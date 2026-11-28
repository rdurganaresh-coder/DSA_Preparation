package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution1276_Number_of_Burgers_with_No_Waste_of_Ingredients {
    public List<Integer> numOfBurgers(int tomatoSlices, int cheeseSlices) {
        int k = 4 * cheeseSlices - tomatoSlices;
        int y = k / 2;
        int x = cheeseSlices - y;
        return k % 2 != 0 || y < 0 || x < 0 ? List.of() : List.of(x, y);
    }

    // ===== Generated test cases (fallback runner: unsupported types (List<Integer> numOfBurgers(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1276_Number_of_Burgers_with_No_Waste_of_Ingredients (unsupported types (List<Integer> numOfBurgers(...)))");
        try {
            Solution1276_Number_of_Burgers_with_No_Waste_of_Ingredients _tcSol = new Solution1276_Number_of_Burgers_with_No_Waste_of_Ingredients();
            Object _res = _tcSol.numOfBurgers(0, 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}