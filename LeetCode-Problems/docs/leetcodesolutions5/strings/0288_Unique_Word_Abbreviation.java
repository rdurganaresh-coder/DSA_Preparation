import util.*;

class ValidWordAbbr0288 {
    private Map<String, Set<String>> d = new HashMap<>();

    public ValidWordAbbr0288(String[] dictionary) {
        for (var s : dictionary) {
            d.computeIfAbsent(abbr(s), k -> new HashSet<>()).add(s);
        }
    }

    public boolean isUnique(String word) {
        var ws = d.get(abbr(word));
        return ws == null || (ws.size() == 1 && ws.contains(word));
    }

    private String abbr(String s) {
        int n = s.length();
        return n < 3 ? s : s.substring(0, 1) + (n - 2) + s.substring(n - 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"ValidWordAbbr\", \"isUnique\", \"isUnique\", \"isUnique\", \"isUnique\", \"isUnique\"] [[[\"deer\", \"door\", \"cake\", \"card\"]], [\"dear\"], [\"cart\"], [\"cane\"], [\"make\"], [\"cake\"]]");
        try {
            ValidWordAbbr0288 _o = new ValidWordAbbr0288(new String[]{"deer", "door", "cake", "card"});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.isUnique("dear")));
            _r.add(LeetCodeUtils.show(_o.isUnique("cart")));
            _r.add(LeetCodeUtils.show(_o.isUnique("cane")));
            _r.add(LeetCodeUtils.show(_o.isUnique("make")));
            _r.add(LeetCodeUtils.show(_o.isUnique("cake")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, false, true, false, true, true]");
        System.out.println();
    }
}

/**
 * Your ValidWordAbbr0288 object will be instantiated and called as such:
 * ValidWordAbbr0288 obj = new ValidWordAbbr0288(dictionary);
 * boolean param_1 = obj.isUnique(word);
 */