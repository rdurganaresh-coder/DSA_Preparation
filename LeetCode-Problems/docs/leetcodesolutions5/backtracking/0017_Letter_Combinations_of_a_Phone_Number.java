import util.*;

class Solution0017_Letter_Combinations_of_a_Phone_Number {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if (digits.length() == 0) {
            return ans;
        }
        ans.add("");
        String[] d = new String[] {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        for (char i : digits.toCharArray()) {
            String s = d[i - '2'];
            List<String> t = new ArrayList<>();
            for (String a : ans) {
                for (String b : s.split("")) {
                    t.add(a + b);
                }
            }
            ans = t;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0017_Letter_Combinations_of_a_Phone_Number _tcSol = new Solution0017_Letter_Combinations_of_a_Phone_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "digits = \"23\"");
        try {
            String digits = "23";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.letterCombinations(digits)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"ad\",\"ae\",\"af\",\"bd\",\"be\",\"bf\",\"cd\",\"ce\",\"cf\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "digits = \"2\"");
        try {
            String digits = "2";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.letterCombinations(digits)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"a\",\"b\",\"c\"]");
        System.out.println();
    }
}