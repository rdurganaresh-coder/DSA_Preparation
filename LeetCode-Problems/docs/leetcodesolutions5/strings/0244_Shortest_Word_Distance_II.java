import util.*;

class WordDistance0244 {
    private Map<String, List<Integer>> d = new HashMap<>();

    public WordDistance0244(String[] wordsDict) {
        for (int i = 0; i < wordsDict.length; ++i) {
            d.computeIfAbsent(wordsDict[i], k -> new ArrayList<>()).add(i);
        }
    }

    public int shortest(String word1, String word2) {
        List<Integer> a = d.get(word1), b = d.get(word2);
        int ans = 0x3f3f3f3f;
        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            ans = Math.min(ans, Math.abs(a.get(i) - b.get(j)));
            if (a.get(i) <= b.get(j)) {
                ++i;
            } else {
                ++j;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"WordDistance\", \"shortest\", \"shortest\"] [[[\"practice\", \"makes\", \"perfect\", \"coding\", \"makes\"]], [\"coding\", \"practice\"], [\"makes\", \"coding\"]]");
        try {
            WordDistance0244 _o = new WordDistance0244(new String[]{"practice", "makes", "perfect", "coding", "makes"});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.shortest("coding", "practice")));
            _r.add(LeetCodeUtils.show(_o.shortest("makes", "coding")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 3, 1]");
        System.out.println();
    }
}

/**
 * Your WordDistance0244 object will be instantiated and called as such:
 * WordDistance0244 obj = new WordDistance0244(wordsDict);
 * int param_1 = obj.shortest(word1,word2);
 */