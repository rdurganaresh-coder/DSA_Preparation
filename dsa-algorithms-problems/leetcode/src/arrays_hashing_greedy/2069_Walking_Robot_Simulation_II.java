package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

class Robot2069 {

    private int mx, my, p, cur;
    private boolean moved;

    public Robot2069(int width, int height) {
        this.mx = width - 1;
        this.my = height - 1;
        this.p = 2 * this.mx + 2 * this.my;
        this.cur = 0;
        this.moved = false;
    }

    public void step(int num) {
        this.moved = true;
        this.cur = (this.cur + num) % this.p;
    }

    public int[] getPos() {
        int d = this.cur;
        int mx = this.mx, my = this.my;

        if (0 <= d && d <= mx) {
            return new int[] {d, 0};
        }
        if (mx < d && d <= mx + my) {
            return new int[] {mx, d - mx};
        }
        if (mx + my < d && d <= 2 * mx + my) {
            return new int[] {mx - (d - (mx + my)), my};
        }
        return new int[] {0, my - (d - (2 * mx + my))};
    }

    public String getDir() {
        int d = this.cur;
        int mx = this.mx, my = this.my;

        if (!this.moved) {
            return "East";
        }
        if (1 <= d && d <= mx) {
            return "East";
        } else if (mx < d && d <= mx + my) {
            return "North";
        } else if (mx + my < d && d <= 2 * mx + my) {
            return "West";
        }
        return "South";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Robot\", \"step\", \"step\", \"getPos\", \"getDir\", \"step\", \"step\", \"step\", \"getPos\", \"getDir\"] [[6, 3], [2], [2], [], [], [2], [1], [4], [], []]");
        try {
            Robot2069 _o = new Robot2069(6, 3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.step(2);
            _r.add("null");
            _o.step(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getPos()));
            _r.add(LeetCodeUtils.show(_o.getDir()));
            _o.step(2);
            _r.add("null");
            _o.step(1);
            _r.add("null");
            _o.step(4);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getPos()));
            _r.add(LeetCodeUtils.show(_o.getDir()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, [4, 0], \"East\", null, null, null, [1, 2], \"West\"]");
        System.out.println();
    }
}

/**
 * Your Robot2069 object will be instantiated and called as such:
 * Robot2069 obj = new Robot2069(width, height);
 * obj.step(num);
 * int[] param_2 = obj.getPos();
 * String param_3 = obj.getDir();
 */
