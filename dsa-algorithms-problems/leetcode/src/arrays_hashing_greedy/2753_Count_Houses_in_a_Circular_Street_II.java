package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;
import util.Street;

/**
 * Definition for a street.
 * class Street {
 *     public Street(int[] doors);
 *     public void closeDoor();
 *     public boolean isDoorOpen();
 *     public void moveRight();
 * }
 */


class Solution2753_Count_Houses_in_a_Circular_Street_II {
    public int houseCount(Street street, int k) {
        while (!street.isDoorOpen()) {
            street.moveRight();
        }
        int ans = 0;
        for (int i = 1; i <= k; ++i) {
            street.moveRight();
            if (street.isDoorOpen()) {
                ans = i;
                street.closeDoor();
            }
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int houseCount(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution2753_Count_Houses_in_a_Circular_Street_II (unsupported types (int houseCount(...)))");
        try {
            Solution2753_Count_Houses_in_a_Circular_Street_II _tcSol = new Solution2753_Count_Houses_in_a_Circular_Street_II();
            Object _res = _tcSol.houseCount(null, 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}