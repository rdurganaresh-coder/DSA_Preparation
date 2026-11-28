package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1423_Maximum_Points_You_Can_Obtain_from_Cards {
    public int maxScore(int[] cardPoints, int k) {
        int s = 0, n = cardPoints.length;
        for (int i = n - k; i < n; ++i) {
            s += cardPoints[i];
        }
        int ans = s;
        for (int i = 0; i < k; ++i) {
            s += cardPoints[i] - cardPoints[n - k + i];
            ans = Math.max(ans, s);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1423_Maximum_Points_You_Can_Obtain_from_Cards _tcSol = new Solution1423_Maximum_Points_You_Can_Obtain_from_Cards();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "cardPoints = [1,2,3,4,5,6,1], k = 3");
        try {
            int[] cardPoints = new int[]{1, 2, 3, 4, 5, 6, 1};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(cardPoints, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "cardPoints = [2,2,2], k = 2");
        try {
            int[] cardPoints = new int[]{2, 2, 2};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(cardPoints, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "cardPoints = [9,7,7,9,7,7,9], k = 7");
        try {
            int[] cardPoints = new int[]{9, 7, 7, 9, 7, 7, 9};
            int k = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(cardPoints, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "55");
        System.out.println();
    }
}