import util.*;

class Solution0791_Custom_Sort_String {
    public String customSortString(String order, String s) {
        int[] d = new int[26];
        for (int i = 0; i < order.length(); ++i) {
            d[order.charAt(i) - 'a'] = i;
        }
        List<Character> cs = new ArrayList<>();
        for (int i = 0; i < s.length(); ++i) {
            cs.add(s.charAt(i));
        }
        cs.sort((a, b) -> d[a - 'a'] - d[b - 'a']);
        return cs.stream().map(String::valueOf).collect(Collectors.joining());
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0791_Custom_Sort_String _tcSol = new Solution0791_Custom_Sort_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "order = \"cba\", s = \"abcd\"");
        try {
            String order = "cba";
            String s = "abcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.customSortString(order, s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"cbad\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "order = \"bcafg\", s = \"abcd\"");
        try {
            String order = "bcafg";
            String s = "abcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.customSortString(order, s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"bcad\"");
        System.out.println();
    }
}