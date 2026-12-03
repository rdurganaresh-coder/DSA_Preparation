import util.*;

class Solution3324_Find_the_Sequence_of_Strings_Appeared_on_the_Screen {
    public List<String> stringSequence(String target) {
        List<String> ans = new ArrayList<>();
        for (char c : target.toCharArray()) {
            String s = ans.isEmpty() ? "" : ans.get(ans.size() - 1);
            for (char a = 'a'; a <= c; ++a) {
                String t = s + a;
                ans.add(t);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3324_Find_the_Sequence_of_Strings_Appeared_on_the_Screen _tcSol = new Solution3324_Find_the_Sequence_of_Strings_Appeared_on_the_Screen();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "target = \"abc\"");
        try {
            String target = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stringSequence(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"a\",\"aa\",\"ab\",\"aba\",\"abb\",\"abc\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "target = \"he\"");
        try {
            String target = "he";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.stringSequence(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"a\",\"b\",\"c\",\"d\",\"e\",\"f\",\"g\",\"h\",\"ha\",\"hb\",\"hc\",\"hd\",\"he\"]");
        System.out.println();
    }
}
