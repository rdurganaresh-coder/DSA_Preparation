package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.Map;
import java.util.TreeMap;

class MyCalendarTwo0731 {
    private final Map<Integer, Integer> tm = new TreeMap<>();

    public MyCalendarTwo0731() {
    }

    public boolean book(int startTime, int endTime) {
        tm.merge(startTime, 1, Integer::sum);
        tm.merge(endTime, -1, Integer::sum);
        int s = 0;
        for (int v : tm.values()) {
            s += v;
            if (s > 2) {
                tm.merge(startTime, -1, Integer::sum);
                tm.merge(endTime, 1, Integer::sum);
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyCalendarTwo\", \"book\", \"book\", \"book\", \"book\", \"book\", \"book\"] [[], [10, 20], [50, 60], [10, 40], [5, 15], [5, 10], [25, 55]]");
        try {
            MyCalendarTwo0731 _o = new MyCalendarTwo0731();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.book(10, 20)));
            _r.add(LeetCodeUtils.show(_o.book(50, 60)));
            _r.add(LeetCodeUtils.show(_o.book(10, 40)));
            _r.add(LeetCodeUtils.show(_o.book(5, 15)));
            _r.add(LeetCodeUtils.show(_o.book(5, 10)));
            _r.add(LeetCodeUtils.show(_o.book(25, 55)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, true, true, false, true, true]");
        System.out.println();
    }
}

/**
 * Your MyCalendarTwo0731 object will be instantiated and called as such:
 * MyCalendarTwo0731 obj = new MyCalendarTwo0731();
 * boolean param_1 = obj.book(startTime,endTime);
 */
