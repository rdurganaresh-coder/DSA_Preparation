package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

class Vector2D0251 {
    private int i;
    private int j;
    private int[][] vec;

    public Vector2D0251(int[][] vec) {
        this.vec = vec;
    }

    public int next() {
        forward();
        return vec[i][j++];
    }

    public boolean hasNext() {
        forward();
        return i < vec.length;
    }

    private void forward() {
        while (i < vec.length && j >= vec[i].length) {
            ++i;
            j = 0;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Vector2D\", \"next\", \"next\", \"next\", \"hasNext\", \"hasNext\", \"next\", \"hasNext\"] [[[[1, 2], [3], [4]]], [], [], [], [], [], [], []]");
        try {
            Vector2D0251 _o = new Vector2D0251(new int[][]{new int[]{1, 2}, new int[]{3}, new int[]{4}});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1, 2, 3, true, true, 4, false]");
        System.out.println();
    }
}

/**
 * Your Vector2D0251 object will be instantiated and called as such:
 * Vector2D0251 obj = new Vector2D0251(vec);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */