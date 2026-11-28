package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1720_Decode_XORed_Array {
    public int[] decode(int[] encoded, int first) {
        int n = encoded.length;
        int[] ans = new int[n + 1];
        ans[0] = first;
        for (int i = 0; i < n; ++i) {
            ans[i + 1] = ans[i] ^ encoded[i];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1720_Decode_XORed_Array _tcSol = new Solution1720_Decode_XORed_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "encoded = [1,2,3], first = 1");
        try {
            int[] encoded = new int[]{1, 2, 3};
            int first = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.decode(encoded, first)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,0,2,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "encoded = [6,2,7,3], first = 4");
        try {
            int[] encoded = new int[]{6, 2, 7, 3};
            int first = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.decode(encoded, first)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,2,0,7,4]");
        System.out.println();
    }
}