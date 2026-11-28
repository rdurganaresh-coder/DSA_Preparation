package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3492_Maximum_Containers_on_a_Ship {
    public int maxContainers(int n, int w, int maxWeight) {
        return Math.min(n * n * w, maxWeight) / w;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3492_Maximum_Containers_on_a_Ship _tcSol = new Solution3492_Maximum_Containers_on_a_Ship();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 2, w = 3, maxWeight = 15");
        try {
            int n = 2;
            int w = 3;
            int maxWeight = 15;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxContainers(n, w, maxWeight)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 3, w = 5, maxWeight = 20");
        try {
            int n = 3;
            int w = 5;
            int maxWeight = 20;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxContainers(n, w, maxWeight)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}
