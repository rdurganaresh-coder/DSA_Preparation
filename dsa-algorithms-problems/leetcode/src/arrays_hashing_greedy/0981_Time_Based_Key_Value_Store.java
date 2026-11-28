package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class TimeMap0981 {
    private Map<String, TreeMap<Integer, String>> ktv = new HashMap<>();

    public TimeMap0981() {
    }

    public void set(String key, String value, int timestamp) {
        ktv.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        if (!ktv.containsKey(key)) {
            return "";
        }
        var tv = ktv.get(key);
        Integer t = tv.floorKey(timestamp);
        return t == null ? "" : tv.get(t);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"TimeMap\", \"set\", \"get\", \"get\", \"set\", \"get\", \"get\"] [[], [\"foo\", \"bar\", 1], [\"foo\", 1], [\"foo\", 3], [\"foo\", \"bar2\", 4], [\"foo\", 4], [\"foo\", 5]]");
        try {
            TimeMap0981 _o = new TimeMap0981();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.set("foo", "bar", 1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get("foo", 1)));
            _r.add(LeetCodeUtils.show(_o.get("foo", 3)));
            _o.set("foo", "bar2", 4);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get("foo", 4)));
            _r.add(LeetCodeUtils.show(_o.get("foo", 5)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, \"bar\", \"bar\", null, \"bar2\", \"bar2\"]");
        System.out.println();
    }
}

/**
 * Your TimeMap0981 object will be instantiated and called as such:
 * TimeMap0981 obj = new TimeMap0981();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */