package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.List;

class Fancy1622_2 {
    private static final int MOD = (int) 1e9 + 7;
    private List<Integer> nums = new ArrayList<>();
    private long a = 1, b;

    public void append(int val) {
        long x = (val - b + MOD) % MOD * qpow(a, MOD - 2) % MOD;
        nums.add((int) x);
    }

    public void addAll(int inc) {
        b = (b + inc) % MOD;
    }

    public void multAll(int m) {
        a = a * m % MOD;
        b = b * m % MOD;
    }

    public int getIndex(int idx) {
        if (idx >= nums.size()) {
            return -1;
        }
        return (int) ((a * nums.get(idx) + b) % MOD);
    }

    private long qpow(long x, int n) {
        long res = 1;
        while (n > 0) {
            if ((n & 1) == 1) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
            n >>= 1;
        }
        return res;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Fancy\", \"append\", \"addAll\", \"append\", \"multAll\", \"getIndex\", \"addAll\", \"append\", \"multAll\", \"getIndex\", \"getIndex\", \"getIndex\"] [[], [2], [3], [7], [2], [0], [3], [10], [2], [0], [1], [2]]");
        try {
            Fancy1622_2 _o = new Fancy1622_2();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.append(2);
            _r.add("null");
            _o.addAll(3);
            _r.add("null");
            _o.append(7);
            _r.add("null");
            _o.multAll(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getIndex(0)));
            _o.addAll(3);
            _r.add("null");
            _o.append(10);
            _r.add("null");
            _o.multAll(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getIndex(0)));
            _r.add(LeetCodeUtils.show(_o.getIndex(1)));
            _r.add(LeetCodeUtils.show(_o.getIndex(2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, null, 10, null, null, null, 26, 34, 20]");
        System.out.println();
    }
}
