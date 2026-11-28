package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1598_Crawler_Log_Folder {
    public int minOperations(String[] logs) {
        int ans = 0;
        for (var v : logs) {
            if ("../".equals(v)) {
                ans = Math.max(0, ans - 1);
            } else if (v.charAt(0) != '.') {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1598_Crawler_Log_Folder _tcSol = new Solution1598_Crawler_Log_Folder();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "logs = [\"d1/\",\"d2/\",\"../\",\"d21/\",\"./\"]");
        try {
            String[] logs = new String[]{"d1/", "d2/", "../", "d21/", "./"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(logs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "logs = [\"d1/\",\"d2/\",\"./\",\"d3/\",\"../\",\"d31/\"]");
        try {
            String[] logs = new String[]{"d1/", "d2/", "./", "d3/", "../", "d31/"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(logs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "logs = [\"d1/\",\"../\",\"../\",\"../\"]");
        try {
            String[] logs = new String[]{"d1/", "../", "../", "../"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(logs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}