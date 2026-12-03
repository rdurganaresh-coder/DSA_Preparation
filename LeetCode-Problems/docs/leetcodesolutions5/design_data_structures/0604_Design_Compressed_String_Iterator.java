import util.*;

class StringIterator0604 {
    private List<Node0604> d = new ArrayList<>();
    private int p;

    public StringIterator0604(String compressedString) {
        int n = compressedString.length();
        int i = 0;
        while (i < n) {
            char c = compressedString.charAt(i);
            int x = 0;
            while (++i < n && Character.isDigit(compressedString.charAt(i))) {
                x = x * 10 + (compressedString.charAt(i) - '0');
            }
            d.add(new Node0604(c, x));
        }
    }

    public char next() {
        if (!hasNext()) {
            return ' ';
        }
        char ans = d.get(p).c;
        if (--d.get(p).x == 0) {
            ++p;
        }
        return ans;
    }

    public boolean hasNext() {
        return p < d.size() && d.get(p).x > 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"StringIterator\", \"next\", \"next\", \"next\", \"next\", \"next\", \"next\", \"hasNext\", \"next\", \"hasNext\"] [[\"L1e2t1C1o1d1e1\"], [], [], [], [], [], [], [], [], []]");
        try {
            StringIterator0604 _o = new StringIterator0604("L1e2t1C1o1d1e1");
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, \"L\", \"e\", \"e\", \"t\", \"C\", \"o\", true, \"d\", true]");
        System.out.println();
    }
}

class Node0604 {
    char c;
    int x;

    Node0604(char c, int x) {
        this.c = c;
        this.x = x;
    }
}

/**
 * Your StringIterator0604 object will be instantiated and called as such:
 * StringIterator0604 obj = new StringIterator0604(compressedString);
 * char param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */