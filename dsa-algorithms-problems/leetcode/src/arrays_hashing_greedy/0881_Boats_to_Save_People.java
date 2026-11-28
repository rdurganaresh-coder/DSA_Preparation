package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0881_Boats_to_Save_People {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int ans = 0;
        for (int i = 0, j = people.length - 1; i <= j; --j) {
            if (people[i] + people[j] <= limit) {
                ++i;
            }
            ++ans;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0881_Boats_to_Save_People _tcSol = new Solution0881_Boats_to_Save_People();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "people = [1,2], limit = 3");
        try {
            int[] people = new int[]{1, 2};
            int limit = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numRescueBoats(people, limit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "people = [3,2,2,1], limit = 3");
        try {
            int[] people = new int[]{3, 2, 2, 1};
            int limit = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numRescueBoats(people, limit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "people = [3,5,3,4], limit = 5");
        try {
            int[] people = new int[]{3, 5, 3, 4};
            int limit = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numRescueBoats(people, limit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}