package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0944_Delete_Columns_to_Make_Sorted {
    public int minDeletionSize(String[] strs) {
        int m = strs[0].length(), n = strs.length;
        int ans = 0;
        for (int j = 0; j < m; ++j) {
            for (int i = 1; i < n; ++i) {
                if (strs[i].charAt(j) < strs[i - 1].charAt(j)) {
                    ++ans;
                    break;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0944_Delete_Columns_to_Make_Sorted _tcSol = new Solution0944_Delete_Columns_to_Make_Sorted();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "strs = [\"cba\",\"daf\",\"ghi\"]");
        try {
            String[] strs = new String[]{"cba", "daf", "ghi"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletionSize(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "strs = [\"a\",\"b\"]");
        try {
            String[] strs = new String[]{"a", "b"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletionSize(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "strs = [\"zyx\",\"wvu\",\"tsr\"]");
        try {
            String[] strs = new String[]{"zyx", "wvu", "tsr"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletionSize(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}