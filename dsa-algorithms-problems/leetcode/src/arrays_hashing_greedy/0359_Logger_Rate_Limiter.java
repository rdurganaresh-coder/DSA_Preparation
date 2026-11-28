package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.HashMap;
import java.util.Map;

class Logger0359 {
    private Map<String, Integer> ts = new HashMap<>();

    public Logger0359() {
    }

    public boolean shouldPrintMessage(int timestamp, String message) {
        int t = ts.getOrDefault(message, 0);
        if (timestamp < t) {
            return false;
        }
        ts.put(message, timestamp + 10);
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Logger\", \"shouldPrintMessage\", \"shouldPrintMessage\", \"shouldPrintMessage\", \"shouldPrintMessage\", \"shouldPrintMessage\", \"shouldPrintMessage\"] [[], [1, \"foo\"], [2, \"bar\"], [3, \"foo\"], [8, \"bar\"], [10, \"foo\"], [11, \"foo\"]]");
        try {
            Logger0359 _o = new Logger0359();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.shouldPrintMessage(1, "foo")));
            _r.add(LeetCodeUtils.show(_o.shouldPrintMessage(2, "bar")));
            _r.add(LeetCodeUtils.show(_o.shouldPrintMessage(3, "foo")));
            _r.add(LeetCodeUtils.show(_o.shouldPrintMessage(8, "bar")));
            _r.add(LeetCodeUtils.show(_o.shouldPrintMessage(10, "foo")));
            _r.add(LeetCodeUtils.show(_o.shouldPrintMessage(11, "foo")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, true, false, false, false, true]");
        System.out.println();
    }
}

/**
 * Your Logger0359 object will be instantiated and called as such:
 * Logger0359 obj = new Logger0359();
 * boolean param_1 = obj.shouldPrintMessage(timestamp,message);
 */
