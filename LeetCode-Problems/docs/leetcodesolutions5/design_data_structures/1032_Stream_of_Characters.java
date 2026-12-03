import util.*;

class Trie1032 {
    Trie1032[] children = new Trie1032[26];
    boolean isEnd = false;

    public void insert(String w) {
        Trie1032 node = this;
        for (int i = w.length() - 1; i >= 0; --i) {
            int idx = w.charAt(i) - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie1032();
            }
            node = node.children[idx];
        }
        node.isEnd = true;
    }

    public boolean query(StringBuilder s) {
        Trie1032 node = this;
        for (int i = s.length() - 1; i >= 0; --i) {
            int idx = s.charAt(i) - 'a';
            if (node.children[idx] == null) {
                return false;
            }
            node = node.children[idx];
            if (node.isEnd) {
                return true;
            }
        }
        return false;
    }
}

class StreamChecker1032 {
    private StringBuilder sb = new StringBuilder();
    private Trie1032 trie = new Trie1032();

    public StreamChecker1032(String[] words) {
        for (String w : words) {
            trie.insert(w);
        }
    }

    public boolean query(char letter) {
        sb.append(letter);
        return trie.query(sb);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"StreamChecker\", \"query\", \"query\", \"query\", \"query\", \"query\", \"query\", \"query\", \"query\", \"query\", \"query\", \"query\", \"query\"] [[[\"cd\", \"f\", \"kl\"]], [\"a\"], [\"b\"], [\"c\"], [\"d\"], [\"e\"], [\"f\"], [\"g\"], [\"h\"], [\"i\"], [\"j\"], [\"k\"], [\"l\"]]");
        try {
            StreamChecker1032 _o = new StreamChecker1032(new String[]{"cd", "f", "kl"});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.query('a')));
            _r.add(LeetCodeUtils.show(_o.query('b')));
            _r.add(LeetCodeUtils.show(_o.query('c')));
            _r.add(LeetCodeUtils.show(_o.query('d')));
            _r.add(LeetCodeUtils.show(_o.query('e')));
            _r.add(LeetCodeUtils.show(_o.query('f')));
            _r.add(LeetCodeUtils.show(_o.query('g')));
            _r.add(LeetCodeUtils.show(_o.query('h')));
            _r.add(LeetCodeUtils.show(_o.query('i')));
            _r.add(LeetCodeUtils.show(_o.query('j')));
            _r.add(LeetCodeUtils.show(_o.query('k')));
            _r.add(LeetCodeUtils.show(_o.query('l')));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, false, false, false, true, false, true, false, false, false, false, false, true]");
        System.out.println();
    }
}

/**
 * Your StreamChecker1032 object will be instantiated and called as such:
 * StreamChecker1032 obj = new StreamChecker1032(words);
 * boolean param_1 = obj.query(letter);
 */