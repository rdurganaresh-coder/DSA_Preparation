import util.*;

class PhoneDirectory0379 {
    private Set<Integer> available = new HashSet<>();

    public PhoneDirectory0379(int maxNumbers) {
        for (int i = 0; i < maxNumbers; ++i) {
            available.add(i);
        }
    }

    public int get() {
        if (available.isEmpty()) {
            return -1;
        }
        int x = available.iterator().next();
        available.remove(x);
        return x;
    }

    public boolean check(int number) {
        return available.contains(number);
    }

    public void release(int number) {
        available.add(number);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"PhoneDirectory\", \"get\", \"get\", \"check\", \"get\", \"check\", \"release\", \"check\"] [[3], [], [], [2], [], [2], [2], [2]]");
        try {
            PhoneDirectory0379 _o = new PhoneDirectory0379(3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get()));
            _r.add(LeetCodeUtils.show(_o.get()));
            _r.add(LeetCodeUtils.show(_o.check(2)));
            _r.add(LeetCodeUtils.show(_o.get()));
            _r.add(LeetCodeUtils.show(_o.check(2)));
            _o.release(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.check(2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 0, 1, true, 2, false, null, true]");
        System.out.println();
    }
}

/**
 * Your PhoneDirectory0379 object will be instantiated and called as such:
 * PhoneDirectory0379 obj = new PhoneDirectory0379(maxNumbers);
 * int param_1 = obj.get();
 * boolean param_2 = obj.check(number);
 * obj.release(number);
 */