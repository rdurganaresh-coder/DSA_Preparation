import util.*;

class HitCounter0362 {
    private List<Integer> ts = new ArrayList<>();

    public HitCounter0362() {
    }

    public void hit(int timestamp) {
        ts.add(timestamp);
    }

    public int getHits(int timestamp) {
        int l = search(timestamp - 300 + 1);
        return ts.size() - l;
    }

    private int search(int x) {
        int l = 0, r = ts.size();
        while (l < r) {
            int mid = (l + r) >> 1;
            if (ts.get(mid) >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"HitCounter\", \"hit\", \"hit\", \"hit\", \"getHits\", \"hit\", \"getHits\", \"getHits\"] [[], [1], [2], [3], [4], [300], [300], [301]]");
        try {
            HitCounter0362 _o = new HitCounter0362();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.hit(1);
            _r.add("null");
            _o.hit(2);
            _r.add("null");
            _o.hit(3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getHits(4)));
            _o.hit(300);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getHits(300)));
            _r.add(LeetCodeUtils.show(_o.getHits(301)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, 3, null, 4, 3]");
        System.out.println();
    }
}

/**
 * Your HitCounter0362 object will be instantiated and called as such:
 * HitCounter0362 obj = new HitCounter0362();
 * obj.hit(timestamp);
 * int param_2 = obj.getHits(timestamp);
 */