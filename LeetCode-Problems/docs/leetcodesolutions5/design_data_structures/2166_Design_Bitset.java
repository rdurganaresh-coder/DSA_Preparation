import util.*;

class Bitset2166 {
    private char[] a;
    private char[] b;
    private int cnt;

    public Bitset2166(int size) {
        a = new char[size];
        b = new char[size];
        Arrays.fill(a, '0');
        Arrays.fill(b, '1');
    }

    public void fix(int idx) {
        if (a[idx] == '0') {
            a[idx] = '1';
            ++cnt;
        }
        b[idx] = '0';
    }

    public void unfix(int idx) {
        if (a[idx] == '1') {
            a[idx] = '0';
            --cnt;
        }
        b[idx] = '1';
    }

    public void flip() {
        char[] t = a;
        a = b;
        b = t;
        cnt = a.length - cnt;
    }

    public boolean all() {
        return cnt == a.length;
    }

    public boolean one() {
        return cnt > 0;
    }

    public int count() {
        return cnt;
    }

    public String toString() {
        return String.valueOf(a);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Bitset\", \"fix\", \"fix\", \"flip\", \"all\", \"unfix\", \"flip\", \"one\", \"unfix\", \"count\", \"toString\"] [[5], [3], [1], [], [], [0], [], [], [0], [], []]");
        try {
            Bitset2166 _o = new Bitset2166(5);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.fix(3);
            _r.add("null");
            _o.fix(1);
            _r.add("null");
            _o.flip();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.all()));
            _o.unfix(0);
            _r.add("null");
            _o.flip();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.one()));
            _o.unfix(0);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.count()));
            _r.add(LeetCodeUtils.show(_o.toString()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, false, null, null, true, null, 2, \"01010\"]");
        System.out.println();
    }
}

/**
 * Your Bitset2166 object will be instantiated and called as such:
 * Bitset2166 obj = new Bitset2166(size);
 * obj.fix(idx);
 * obj.unfix(idx);
 * obj.flip();
 * boolean param_4 = obj.all();
 * boolean param_5 = obj.one();
 * int param_6 = obj.count();
 * String param_7 = obj.toString();
 */