import util.*;

class Solution0049_Group_Anagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> d = new HashMap<>();
        for (String s : strs) {
            char[] t = s.toCharArray();
            Arrays.sort(t);
            String k = String.valueOf(t);
            d.computeIfAbsent(k, key -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(d.values());
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0049_Group_Anagrams _tcSol = new Solution0049_Group_Anagrams();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "strs = [\"eat\",\"tea\",\"tan\",\"ate\",\"nat\",\"bat\"]");
        try {
            String[] strs = new String[]{"eat", "tea", "tan", "ate", "nat", "bat"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.groupAnagrams(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[\"bat\"],[\"nat\",\"tan\"],[\"ate\",\"eat\",\"tea\"]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "strs = [\"\"]");
        try {
            String[] strs = new String[]{""};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.groupAnagrams(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[\"\"]]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "strs = [\"a\"]");
        try {
            String[] strs = new String[]{"a"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.groupAnagrams(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[\"a\"]]");
        System.out.println();
    }
}