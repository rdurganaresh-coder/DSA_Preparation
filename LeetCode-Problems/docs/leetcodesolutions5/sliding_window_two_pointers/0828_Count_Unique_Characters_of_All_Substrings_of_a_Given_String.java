import util.*;

class Solution0828_Count_Unique_Characters_of_All_Substrings_of_a_Given_String {
    public int uniqueLetterString(String s) {
        List<Integer>[] d = new List[26];
        Arrays.setAll(d, k -> new ArrayList<>());
        for (int i = 0; i < 26; ++i) {
            d[i].add(-1);
        }
        for (int i = 0; i < s.length(); ++i) {
            d[s.charAt(i) - 'A'].add(i);
        }
        int ans = 0;
        for (var v : d) {
            v.add(s.length());
            for (int i = 1; i < v.size() - 1; ++i) {
                ans += (v.get(i) - v.get(i - 1)) * (v.get(i + 1) - v.get(i));
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0828_Count_Unique_Characters_of_All_Substrings_of_a_Given_String _tcSol = new Solution0828_Count_Unique_Characters_of_All_Substrings_of_a_Given_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"ABC\"");
        try {
            String s = "ABC";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.uniqueLetterString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"ABA\"");
        try {
            String s = "ABA";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.uniqueLetterString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"LEETCODE\"");
        try {
            String s = "LEETCODE";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.uniqueLetterString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "92");
        System.out.println();
    }
}