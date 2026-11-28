package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0605_Can_Place_Flowers {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int m = flowerbed.length;
        for (int i = 0; i < m; ++i) {
            int l = i == 0 ? 0 : flowerbed[i - 1];
            int r = i == m - 1 ? 0 : flowerbed[i + 1];
            if (l + flowerbed[i] + r == 0) {
                flowerbed[i] = 1;
                --n;
            }
        }
        return n <= 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0605_Can_Place_Flowers _tcSol = new Solution0605_Can_Place_Flowers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "flowerbed = [1,0,0,0,1], n = 1");
        try {
            int[] flowerbed = new int[]{1, 0, 0, 0, 1};
            int n = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canPlaceFlowers(flowerbed, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "flowerbed = [1,0,0,0,1], n = 2");
        try {
            int[] flowerbed = new int[]{1, 0, 0, 0, 1};
            int n = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canPlaceFlowers(flowerbed, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}