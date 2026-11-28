package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

class Solution0636_Exclusive_Time_of_Functions {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] ans = new int[n];
        Deque<Integer> stk = new ArrayDeque<>();
        int pre = 0;
        for (var log : logs) {
            var parts = log.split(":");
            int i = Integer.parseInt(parts[0]);
            int cur = Integer.parseInt(parts[2]);
            if (parts[1].charAt(0) == 's') {
                if (!stk.isEmpty()) {
                    ans[stk.peek()] += cur - pre;
                }
                stk.push(i);
                pre = cur;
            } else {
                ans[stk.pop()] += cur - pre + 1;
                pre = cur + 1;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0636_Exclusive_Time_of_Functions _tcSol = new Solution0636_Exclusive_Time_of_Functions();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 2, logs = [\"0:start:0\",\"1:start:2\",\"1:end:5\",\"0:end:6\"]");
        try {
            int n = 2;
            List<String> logs = LeetCodeUtils.list("0:start:0", "1:start:2", "1:end:5", "0:end:6");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.exclusiveTime(n, logs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 1, logs = [\"0:start:0\",\"0:start:2\",\"0:end:5\",\"0:start:6\",\"0:end:6\",\"0:end:7\"]");
        try {
            int n = 1;
            List<String> logs = LeetCodeUtils.list("0:start:0", "0:start:2", "0:end:5", "0:start:6", "0:end:6", "0:end:7");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.exclusiveTime(n, logs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[8]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 2, logs = [\"0:start:0\",\"0:start:2\",\"0:end:5\",\"1:start:6\",\"1:end:6\",\"0:end:7\"]");
        try {
            int n = 2;
            List<String> logs = LeetCodeUtils.list("0:start:0", "0:start:2", "0:end:5", "1:start:6", "1:end:6", "0:end:7");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.exclusiveTime(n, logs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,1]");
        System.out.println();
    }
}
