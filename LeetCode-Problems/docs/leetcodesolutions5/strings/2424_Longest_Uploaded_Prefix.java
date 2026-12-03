import util.*;

class LUPrefix2424 {
    private int r;
    private Set<Integer> s = new HashSet<>();

    public LUPrefix2424(int n) {
    }

    public void upload(int video) {
        s.add(video);
        while (s.contains(r + 1)) {
            ++r;
        }
    }

    public int longest() {
        return r;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"LUPrefix\", \"upload\", \"longest\", \"upload\", \"longest\", \"upload\", \"longest\"] [[4], [3], [], [1], [], [2], []]");
        try {
            LUPrefix2424 _o = new LUPrefix2424(4);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.upload(3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.longest()));
            _o.upload(1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.longest()));
            _o.upload(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.longest()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, 0, null, 1, null, 3]");
        System.out.println();
    }
}

/**
 * Your LUPrefix2424 object will be instantiated and called as such:
 * LUPrefix2424 obj = new LUPrefix2424(n);
 * obj.upload(video);
 * int param_2 = obj.longest();
 */