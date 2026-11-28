package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class RandomizedSet0380 {
    private Map<Integer, Integer> d = new HashMap<>();
    private List<Integer> q = new ArrayList<>();
    private Random rnd = new Random();

    public RandomizedSet0380() {
    }

    public boolean insert(int val) {
        if (d.containsKey(val)) {
            return false;
        }
        d.put(val, q.size());
        q.add(val);
        return true;
    }

    public boolean remove(int val) {
        if (!d.containsKey(val)) {
            return false;
        }
        int i = d.get(val);
        d.put(q.get(q.size() - 1), i);
        q.set(i, q.get(q.size() - 1));
        q.remove(q.size() - 1);
        d.remove(val);
        return true;
    }

    public int getRandom() {
        return q.get(rnd.nextInt(q.size()));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"RandomizedSet\", \"insert\", \"remove\", \"insert\", \"getRandom\", \"remove\", \"insert\", \"getRandom\"] [[], [1], [2], [2], [], [1], [2], []]");
        try {
            RandomizedSet0380 _o = new RandomizedSet0380();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.insert(1)));
            _r.add(LeetCodeUtils.show(_o.remove(2)));
            _r.add(LeetCodeUtils.show(_o.insert(2)));
            _r.add(LeetCodeUtils.show(_o.getRandom()));
            _r.add(LeetCodeUtils.show(_o.remove(1)));
            _r.add(LeetCodeUtils.show(_o.insert(2)));
            _r.add(LeetCodeUtils.show(_o.getRandom()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, false, true, 2, true, false, 2]");
        System.out.println();
    }
}

/**
 * Your RandomizedSet0380 object will be instantiated and called as such:
 * RandomizedSet0380 obj = new RandomizedSet0380();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */