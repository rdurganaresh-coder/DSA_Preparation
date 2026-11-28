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
 *     public void openDoor();
 *     public void closeDoor();
 *     public boolean isDoorOpen();
 *     public void moveRight();
 *     public void moveLeft();
 * }
 */


class Solution2728_Count_Houses_in_a_Circular_Street {
    public int houseCount(Street street, int k) {
        while (k-- > 0) {
            street.openDoor();
            street.moveLeft();
        }
        int ans = 0;
        while (street.isDoorOpen()) {
            ++ans;
            street.closeDoor();
            street.moveLeft();
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int houseCount(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution2728_Count_Houses_in_a_Circular_Street (unsupported types (int houseCount(...)))");
        try {
            Solution2728_Count_Houses_in_a_Circular_Street _tcSol = new Solution2728_Count_Houses_in_a_Circular_Street();
            Object _res = _tcSol.houseCount(null, 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}