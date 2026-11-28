package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0393_UTF_8_Validation {
    public boolean validUtf8(int[] data) {
        int cnt = 0;
        for (int v : data) {
            if (cnt > 0) {
                if (v >> 6 != 0b10) {
                    return false;
                }
                --cnt;
            } else if (v >> 7 == 0) {
                cnt = 0;
            } else if (v >> 5 == 0b110) {
                cnt = 1;
            } else if (v >> 4 == 0b1110) {
                cnt = 2;
            } else if (v >> 3 == 0b11110) {
                cnt = 3;
            } else {
                return false;
            }
        }
        return cnt == 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0393_UTF_8_Validation _tcSol = new Solution0393_UTF_8_Validation();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "data = [197,130,1]");
        try {
            int[] data = new int[]{197, 130, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validUtf8(data)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "data = [235,140,4]");
        try {
            int[] data = new int[]{235, 140, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validUtf8(data)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}