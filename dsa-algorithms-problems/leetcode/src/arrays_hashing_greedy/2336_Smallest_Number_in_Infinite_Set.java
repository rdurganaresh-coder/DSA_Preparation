package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.TreeSet;

class SmallestInfiniteSet2336 {
    private TreeSet<Integer> s = new TreeSet<>();

    public SmallestInfiniteSet2336() {
        for (int i = 1; i <= 1000; ++i) {
            s.add(i);
        }
    }

    public int popSmallest() {
        return s.pollFirst();
    }

    public void addBack(int num) {
        s.add(num);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"SmallestInfiniteSet\", \"addBack\", \"popSmallest\", \"popSmallest\", \"popSmallest\", \"addBack\", \"popSmallest\", \"popSmallest\", \"popSmallest\"] [[], [2], [], [], [], [1], [], [], []]");
        try {
            SmallestInfiniteSet2336 _o = new SmallestInfiniteSet2336();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.addBack(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.popSmallest()));
            _r.add(LeetCodeUtils.show(_o.popSmallest()));
            _r.add(LeetCodeUtils.show(_o.popSmallest()));
            _o.addBack(1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.popSmallest()));
            _r.add(LeetCodeUtils.show(_o.popSmallest()));
            _r.add(LeetCodeUtils.show(_o.popSmallest()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, 1, 2, 3, null, 1, 4, 5]");
        System.out.println();
    }
}

/**
 * Your SmallestInfiniteSet2336 object will be instantiated and called as such:
 * SmallestInfiniteSet2336 obj = new SmallestInfiniteSet2336();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */