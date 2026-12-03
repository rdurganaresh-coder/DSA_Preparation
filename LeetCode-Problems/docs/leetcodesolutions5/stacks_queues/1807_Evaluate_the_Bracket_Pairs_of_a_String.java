import util.*;

class Solution1807_Evaluate_the_Bracket_Pairs_of_a_String {
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> d = new HashMap<>(knowledge.size());
        for (var e : knowledge) {
            d.put(e.get(0), e.get(1));
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == '(') {
                int j = s.indexOf(')', i + 1);
                ans.append(d.getOrDefault(s.substring(i + 1, j), "?"));
                i = j;
            } else {
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1807_Evaluate_the_Bracket_Pairs_of_a_String _tcSol = new Solution1807_Evaluate_the_Bracket_Pairs_of_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"(name)is(age)yearsold\", knowledge = [[\"name\",\"bob\"],[\"age\",\"two\"]]");
        try {
            String s = "(name)is(age)yearsold";
            List<List<String>> knowledge = LeetCodeUtils.list(LeetCodeUtils.list("name", "bob"), LeetCodeUtils.list("age", "two"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.evaluate(s, knowledge)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"bobistwoyearsold\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"hi(name)\", knowledge = [[\"a\",\"b\"]]");
        try {
            String s = "hi(name)";
            List<List<String>> knowledge = LeetCodeUtils.list(LeetCodeUtils.list("a", "b"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.evaluate(s, knowledge)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"hi?\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"(a)(a)(a)aaa\", knowledge = [[\"a\",\"yes\"]]");
        try {
            String s = "(a)(a)(a)aaa";
            List<List<String>> knowledge = LeetCodeUtils.list(LeetCodeUtils.list("a", "yes"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.evaluate(s, knowledge)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"yesyesyesaaa\"");
        System.out.println();
    }
}