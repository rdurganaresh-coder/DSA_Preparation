import util.*;

class Solution2785_Sort_Vowels_in_a_String {
    public String sortVowels(String s) {
        List<Character> vs = new ArrayList<>();
        char[] cs = s.toCharArray();
        for (char c : cs) {
            char d = Character.toLowerCase(c);
            if (d == 'a' || d == 'e' || d == 'i' || d == 'o' || d == 'u') {
                vs.add(c);
            }
        }
        Collections.sort(vs);
        for (int i = 0, j = 0; i < cs.length; ++i) {
            char d = Character.toLowerCase(cs[i]);
            if (d == 'a' || d == 'e' || d == 'i' || d == 'o' || d == 'u') {
                cs[i] = vs.get(j++);
            }
        }
        return String.valueOf(cs);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2785_Sort_Vowels_in_a_String _tcSol = new Solution2785_Sort_Vowels_in_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"lEetcOde\"");
        try {
            String s = "lEetcOde";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortVowels(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"lEOtcede\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"lYmpH\"");
        try {
            String s = "lYmpH";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortVowels(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"lYmpH\"");
        System.out.println();
    }
}