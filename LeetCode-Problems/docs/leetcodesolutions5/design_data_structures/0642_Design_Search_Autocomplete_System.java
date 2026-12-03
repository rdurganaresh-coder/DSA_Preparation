import util.*;

class Trie0642 {
    Trie0642[] children = new Trie0642[27];
    int v;
    String w = "";

    void insert(String w, int t) {
        Trie0642 node = this;
        for (char c : w.toCharArray()) {
            int idx = c == ' ' ? 26 : c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie0642();
            }
            node = node.children[idx];
        }
        node.v += t;
        node.w = w;
    }

    Trie0642 search(String pref) {
        Trie0642 node = this;
        for (char c : pref.toCharArray()) {
            int idx = c == ' ' ? 26 : c - 'a';
            if (node.children[idx] == null) {
                return null;
            }
            node = node.children[idx];
        }
        return node;
    }
}

class AutocompleteSystem0642 {
    private Trie0642 trie = new Trie0642();
    private StringBuilder t = new StringBuilder();

    public AutocompleteSystem0642(String[] sentences, int[] times) {
        int i = 0;
        for (String s : sentences) {
            trie.insert(s, times[i++]);
        }
    }

    public List<String> input(char c) {
        List<String> res = new ArrayList<>();
        if (c == '#') {
            trie.insert(t.toString(), 1);
            t = new StringBuilder();
            return res;
        }
        t.append(c);
        Trie0642 node = trie.search(t.toString());
        if (node == null) {
            return res;
        }
        PriorityQueue<Trie0642> q
            = new PriorityQueue<>((a, b) -> a.v == b.v ? b.w.compareTo(a.w) : a.v - b.v);
        dfs(node, q);
        while (!q.isEmpty()) {
            res.add(0, q.poll().w);
        }
        return res;
    }

    private void dfs(Trie0642 node, PriorityQueue q) {
        if (node == null) {
            return;
        }
        if (node.v > 0) {
            q.offer(node);
            if (q.size() > 3) {
                q.poll();
            }
        }
        for (Trie0642 nxt : node.children) {
            dfs(nxt, q);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"AutocompleteSystem\", \"input\", \"input\", \"input\", \"input\"] [[[\"i love you\", \"island\", \"iroman\", \"i love leetcode\"], [5, 3, 2, 2]], [\"i\"], [\" \"], [\"a\"], [\"#\"]]");
        try {
            AutocompleteSystem0642 _o = new AutocompleteSystem0642(new String[]{"i love you", "island", "iroman", "i love leetcode"}, new int[]{5, 3, 2, 2});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.input('i')));
            _r.add(LeetCodeUtils.show(_o.input(' ')));
            _r.add(LeetCodeUtils.show(_o.input('a')));
            _r.add(LeetCodeUtils.show(_o.input('#')));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, [\"i love you\", \"island\", \"i love leetcode\"], [\"i love you\", \"i love leetcode\"], [], []]");
        System.out.println();
    }
}

/**
 * Your AutocompleteSystem0642 object will be instantiated and called as such:
 * AutocompleteSystem0642 obj = new AutocompleteSystem0642(sentences, times);
 * List<String> param_1 = obj.input(c);
 */