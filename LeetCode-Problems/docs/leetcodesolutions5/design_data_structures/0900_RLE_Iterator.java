import util.*;

class RLEIterator0900 {
    private int[] encoding;
    private int i;
    private int j;

    public RLEIterator0900(int[] encoding) {
        this.encoding = encoding;
    }

    public int next(int n) {
        while (i < encoding.length) {
            if (encoding[i] - j < n) {
                n -= (encoding[i] - j);
                i += 2;
                j = 0;
            } else {
                j += n;
                return encoding[i + 1];
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"RLEIterator\", \"next\", \"next\", \"next\", \"next\"] [[[3, 8, 0, 9, 2, 5]], [2], [1], [1], [2]]");
        try {
            RLEIterator0900 _o = new RLEIterator0900(new int[]{3, 8, 0, 9, 2, 5});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.next(2)));
            _r.add(LeetCodeUtils.show(_o.next(1)));
            _r.add(LeetCodeUtils.show(_o.next(1)));
            _r.add(LeetCodeUtils.show(_o.next(2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 8, 8, 5, -1]");
        System.out.println();
    }
}

/**
 * Your RLEIterator0900 object will be instantiated and called as such:
 * RLEIterator0900 obj = new RLEIterator0900(encoding);
 * int param_1 = obj.next(n);
 */