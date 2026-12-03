import util.*;

class WordFilter0745 {
    private Map<String, Integer> d = new HashMap<>();

    public WordFilter0745(String[] words) {
        for (int k = 0; k < words.length; ++k) {
            String w = words[k];
            int n = w.length();
            for (int i = 0; i <= n; ++i) {
                String a = w.substring(0, i);
                for (int j = 0; j <= n; ++j) {
                    String b = w.substring(j);
                    d.put(a + "." + b, k);
                }
            }
        }
    }

    public int f(String pref, String suff) {
        return d.getOrDefault(pref + "." + suff, -1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"WordFilter\", \"f\"] [[[\"apple\"]], [\"a\", \"e\"]]");
        try {
            WordFilter0745 _o = new WordFilter0745(new String[]{"apple"});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.f("a", "e")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 0]");
        System.out.println();
    }
}

/**
 * Your WordFilter0745 object will be instantiated and called as such:
 * WordFilter0745 obj = new WordFilter0745(words);
 * int param_1 = obj.f(pref,suff);
 */