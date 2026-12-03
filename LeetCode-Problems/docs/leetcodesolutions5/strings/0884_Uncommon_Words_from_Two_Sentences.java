import util.*;

class Solution0884_Uncommon_Words_from_Two_Sentences {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String, Integer> cnt = new HashMap<>();
        for (String s : s1.split(" ")) {
            cnt.merge(s, 1, Integer::sum);
        }
        for (String s : s2.split(" ")) {
            cnt.merge(s, 1, Integer::sum);
        }
        List<String> ans = new ArrayList<>();
        for (var e : cnt.entrySet()) {
            if (e.getValue() == 1) {
                ans.add(e.getKey());
            }
        }
        return ans.toArray(new String[0]);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0884_Uncommon_Words_from_Two_Sentences _tcSol = new Solution0884_Uncommon_Words_from_Two_Sentences();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s1 = \"this apple is sweet\", s2 = \"this apple is sour\"");
        try {
            String s1 = "this apple is sweet";
            String s2 = "this apple is sour";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.uncommonFromSentences(s1, s2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"sweet\",\"sour\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s1 = \"apple apple\", s2 = \"banana\"");
        try {
            String s1 = "apple apple";
            String s2 = "banana";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.uncommonFromSentences(s1, s2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"banana\"]");
        System.out.println();
    }
}