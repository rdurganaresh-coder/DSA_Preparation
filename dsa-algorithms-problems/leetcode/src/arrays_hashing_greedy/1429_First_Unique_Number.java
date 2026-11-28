package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

class FirstUnique1429 {
    private Map<Integer, Integer> cnt = new HashMap<>();
    private Set<Integer> unique = new LinkedHashSet<>();

    public FirstUnique1429(int[] nums) {
        for (int v : nums) {
            cnt.put(v, cnt.getOrDefault(v, 0) + 1);
        }
        for (int v : nums) {
            if (cnt.get(v) == 1) {
                unique.add(v);
            }
        }
    }

    public int showFirstUnique() {
        return unique.isEmpty() ? -1 : unique.iterator().next();
    }

    public void add(int value) {
        cnt.put(value, cnt.getOrDefault(value, 0) + 1);
        if (cnt.get(value) == 1) {
            unique.add(value);
        } else {
            unique.remove(value);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"FirstUnique\",\"showFirstUnique\",\"add\",\"showFirstUnique\",\"add\",\"showFirstUnique\",\"add\",\"showFirstUnique\"] [[[2,3,5]],[],[5],[],[2],[],[3],[]]");
        try {
            FirstUnique1429 _o = new FirstUnique1429(new int[]{2, 3, 5});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.showFirstUnique()));
            _o.add(5);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.showFirstUnique()));
            _o.add(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.showFirstUnique()));
            _o.add(3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.showFirstUnique()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,2,null,2,null,3,null,-1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"FirstUnique\",\"showFirstUnique\",\"add\",\"add\",\"add\",\"add\",\"add\",\"showFirstUnique\"] [[[7,7,7,7,7,7]],[],[7],[3],[3],[7],[17],[]]");
        try {
            FirstUnique1429 _o = new FirstUnique1429(new int[]{7, 7, 7, 7, 7, 7});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.showFirstUnique()));
            _o.add(7);
            _r.add("null");
            _o.add(3);
            _r.add("null");
            _o.add(3);
            _r.add("null");
            _o.add(7);
            _r.add("null");
            _o.add(17);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.showFirstUnique()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,-1,null,null,null,null,null,17]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "[\"FirstUnique\",\"showFirstUnique\",\"add\",\"showFirstUnique\"] [[[809]],[],[809],[]]");
        try {
            FirstUnique1429 _o = new FirstUnique1429(new int[]{809});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.showFirstUnique()));
            _o.add(809);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.showFirstUnique()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,809,null,-1]");
        System.out.println();
    }
}

/**
 * Your FirstUnique1429 object will be instantiated and called as such:
 * FirstUnique1429 obj = new FirstUnique1429(nums);
 * int param_1 = obj.showFirstUnique();
 * obj.add(value);
 */