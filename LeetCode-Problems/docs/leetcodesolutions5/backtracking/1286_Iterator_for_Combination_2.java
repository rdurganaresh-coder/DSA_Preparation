import util.*;

class CombinationIterator1286_2 {
    private int curr;
    private int size;
    private char[] cs;

    public CombinationIterator1286_2(String characters, int combinationLength) {
        int n = characters.length();
        curr = (1 << n) - 1;
        size = combinationLength;
        cs = new char[n];
        for (int i = 0; i < n; ++i) {
            cs[i] = characters.charAt(n - i - 1);
        }
    }

    public String next() {
        while (curr >= 0 && Integer.bitCount(curr) != size) {
            --curr;
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < cs.length; ++i) {
            if (((curr >> i) & 1) == 1) {
                ans.append(cs[i]);
            }
        }
        --curr;
        return ans.reverse().toString();
    }

    public boolean hasNext() {
        while (curr >= 0 && Integer.bitCount(curr) != size) {
            --curr;
        }
        return curr >= 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"CombinationIterator\", \"next\", \"hasNext\", \"next\", \"hasNext\", \"next\", \"hasNext\"] [[\"abc\", 2], [], [], [], [], [], []]");
        try {
            CombinationIterator1286_2 _o = new CombinationIterator1286_2("abc", 2);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            _r.add(LeetCodeUtils.show(_o.next()));
            _r.add(LeetCodeUtils.show(_o.hasNext()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, \"ab\", true, \"ac\", true, \"bc\", false]");
        System.out.println();
    }
}

/**
 * Your CombinationIterator1286_2 object will be instantiated and called as such:
 * CombinationIterator1286_2 obj = new CombinationIterator1286_2(characters, combinationLength);
 * String param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */