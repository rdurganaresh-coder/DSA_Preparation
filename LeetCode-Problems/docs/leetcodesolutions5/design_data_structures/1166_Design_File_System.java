import util.*;

class Trie1166 {
    Map<String, Trie1166> children = new HashMap<>();
    int v;

    Trie1166(int v) {
        this.v = v;
    }

    boolean insert(String w, int v) {
        Trie1166 node = this;
        var ps = w.split("/");
        for (int i = 1; i < ps.length - 1; ++i) {
            var p = ps[i];
            if (!node.children.containsKey(p)) {
                return false;
            }
            node = node.children.get(p);
        }
        if (node.children.containsKey(ps[ps.length - 1])) {
            return false;
        }
        node.children.put(ps[ps.length - 1], new Trie1166(v));
        return true;
    }

    int search(String w) {
        Trie1166 node = this;
        var ps = w.split("/");
        for (int i = 1; i < ps.length; ++i) {
            var p = ps[i];
            if (!node.children.containsKey(p)) {
                return -1;
            }
            node = node.children.get(p);
        }
        return node.v;
    }
}

class FileSystem1166 {
    private Trie1166 trie = new Trie1166(-1);

    public FileSystem1166() {
    }

    public boolean createPath(String path, int value) {
        return trie.insert(path, value);
    }

    public int get(String path) {
        return trie.search(path);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"FileSystem\",\"createPath\",\"get\"] [[],[\"/a\",1],[\"/a\"]]");
        try {
            FileSystem1166 _o = new FileSystem1166();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.createPath("/a", 1)));
            _r.add(LeetCodeUtils.show(_o.get("/a")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,true,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"FileSystem\",\"createPath\",\"createPath\",\"get\",\"createPath\",\"get\"] [[],[\"/leet\",1],[\"/leet/code\",2],[\"/leet/code\"],[\"/c/d\",1],[\"/c\"]]");
        try {
            FileSystem1166 _o = new FileSystem1166();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.createPath("/leet", 1)));
            _r.add(LeetCodeUtils.show(_o.createPath("/leet/code", 2)));
            _r.add(LeetCodeUtils.show(_o.get("/leet/code")));
            _r.add(LeetCodeUtils.show(_o.createPath("/c/d", 1)));
            _r.add(LeetCodeUtils.show(_o.get("/c")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,true,true,2,false,-1]");
        System.out.println();
    }
}

/**
 * Your FileSystem1166 object will be instantiated and called as such:
 * FileSystem1166 obj = new FileSystem1166();
 * boolean param_1 = obj.createPath(path,value);
 * int param_2 = obj.get(path);
 */