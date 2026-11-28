package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.TreeMap;

class MyCalendar0729 {
    private final TreeMap<Integer, Integer> tm = new TreeMap<>();

    public MyCalendar0729() {
    }

    public boolean book(int startTime, int endTime) {
        var e = tm.ceilingEntry(startTime + 1);
        if (e != null && e.getValue() < endTime) {
            return false;
        }
        tm.put(endTime, startTime);
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyCalendar\", \"book\", \"book\", \"book\"] [[], [10, 20], [15, 25], [20, 30]]");
        try {
            MyCalendar0729 _o = new MyCalendar0729();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.book(10, 20)));
            _r.add(LeetCodeUtils.show(_o.book(15, 25)));
            _r.add(LeetCodeUtils.show(_o.book(20, 30)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, false, true]");
        System.out.println();
    }
}

/**
 * Your MyCalendar0729 object will be instantiated and called as such:
 * MyCalendar0729 obj = new MyCalendar0729();
 * boolean param_1 = obj.book(startTime,endTime);
 */
