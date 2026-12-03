import util.*;

class Trie1948 {
    Map<String, Trie1948> children;
    boolean deleted;

    public Trie1948() {
        children = new HashMap<>();
        deleted = false;
    }
}

class Solution1948_Delete_Duplicate_Folders_in_System {
    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Trie1948 root = new Trie1948();
        for (List<String> path : paths) {
            Trie1948 cur = root;
            for (String name : path) {
                if (!cur.children.containsKey(name)) {
                    cur.children.put(name, new Trie1948());
                }
                cur = cur.children.get(name);
            }
        }

        Map<String, Trie1948> g = new HashMap<>();

        var dfs = new Function<Trie1948, String>() {
            @Override
            public String apply(Trie1948 node) {
                if (node.children.isEmpty()) {
                    return "";
                }
                List<String> subs = new ArrayList<>();
                for (var entry : node.children.entrySet()) {
                    subs.add(entry.getKey() + "(" + apply(entry.getValue()) + ")");
                }
                Collections.sort(subs);
                String s = String.join("", subs);
                if (g.containsKey(s)) {
                    node.deleted = true;
                    g.get(s).deleted = true;
                } else {
                    g.put(s, node);
                }
                return s;
            }
        };

        dfs.apply(root);

        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();

        var dfs2 = new Function<Trie1948, Void>() {
            @Override
            public Void apply(Trie1948 node) {
                if (node.deleted) {
                    return null;
                }
                if (!path.isEmpty()) {
                    ans.add(new ArrayList<>(path));
                }
                for (Map.Entry<String, Trie1948> entry : node.children.entrySet()) {
                    path.add(entry.getKey());
                    apply(entry.getValue());
                    path.remove(path.size() - 1);
                }
                return null;
            }
        };

        dfs2.apply(root);

        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1948_Delete_Duplicate_Folders_in_System _tcSol = new Solution1948_Delete_Duplicate_Folders_in_System();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "paths = [[\"a\"],[\"c\"],[\"d\"],[\"a\",\"b\"],[\"c\",\"b\"],[\"d\",\"a\"]]");
        try {
            List<List<String>> paths = LeetCodeUtils.list(LeetCodeUtils.list("a"), LeetCodeUtils.list("c"), LeetCodeUtils.list("d"), LeetCodeUtils.list("a", "b"), LeetCodeUtils.list("c", "b"), LeetCodeUtils.list("d", "a"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deleteDuplicateFolder(paths)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[\"d\"],[\"d\",\"a\"]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "paths = [[\"a\"],[\"c\"],[\"a\",\"b\"],[\"c\",\"b\"],[\"a\",\"b\",\"x\"],[\"a\",\"b\",\"x\",\"y\"],[\"w\"],[\"w\",\"y\"]]");
        try {
            List<List<String>> paths = LeetCodeUtils.list(LeetCodeUtils.list("a"), LeetCodeUtils.list("c"), LeetCodeUtils.list("a", "b"), LeetCodeUtils.list("c", "b"), LeetCodeUtils.list("a", "b", "x"), LeetCodeUtils.list("a", "b", "x", "y"), LeetCodeUtils.list("w"), LeetCodeUtils.list("w", "y"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deleteDuplicateFolder(paths)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[\"c\"],[\"c\",\"b\"],[\"a\"],[\"a\",\"b\"]]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "paths = [[\"a\",\"b\"],[\"c\",\"d\"],[\"c\"],[\"a\"]]");
        try {
            List<List<String>> paths = LeetCodeUtils.list(LeetCodeUtils.list("a", "b"), LeetCodeUtils.list("c", "d"), LeetCodeUtils.list("c"), LeetCodeUtils.list("a"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deleteDuplicateFolder(paths)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[\"c\"],[\"c\",\"d\"],[\"a\"],[\"a\",\"b\"]]");
        System.out.println();
    }
}
