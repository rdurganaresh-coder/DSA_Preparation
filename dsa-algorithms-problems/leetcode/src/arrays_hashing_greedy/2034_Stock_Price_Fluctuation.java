package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class StockPrice2034 {
    private Map<Integer, Integer> d = new HashMap<>();
    private TreeMap<Integer, Integer> ls = new TreeMap<>();
    private int last;

    public StockPrice2034() {
    }

    public void update(int timestamp, int price) {
        if (d.containsKey(timestamp)) {
            int old = d.get(timestamp);
            if (ls.merge(old, -1, Integer::sum) == 0) {
                ls.remove(old);
            }
        }
        d.put(timestamp, price);
        ls.merge(price, 1, Integer::sum);
        last = Math.max(last, timestamp);
    }

    public int current() {
        return d.get(last);
    }

    public int maximum() {
        return ls.lastKey();
    }

    public int minimum() {
        return ls.firstKey();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"StockPrice\", \"update\", \"update\", \"current\", \"maximum\", \"update\", \"maximum\", \"update\", \"minimum\"] [[], [1, 10], [2, 5], [], [], [1, 3], [], [4, 2], []]");
        try {
            StockPrice2034 _o = new StockPrice2034();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.update(1, 10);
            _r.add("null");
            _o.update(2, 5);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.current()));
            _r.add(LeetCodeUtils.show(_o.maximum()));
            _o.update(1, 3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.maximum()));
            _o.update(4, 2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.minimum()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, 5, 10, null, 5, null, 2]");
        System.out.println();
    }
}

/**
 * Your StockPrice2034 object will be instantiated and called as such:
 * StockPrice2034 obj = new StockPrice2034();
 * obj.update(timestamp,price);
 * int param_2 = obj.current();
 * int param_3 = obj.maximum();
 * int param_4 = obj.minimum();
 */