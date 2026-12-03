import util.*;

class Solution2062_Count_Vowel_Substrings_of_a_String {
    public int countVowelSubstrings(String word) {
        int n = word.length();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            Set<Character> t = new HashSet<>();
            for (int j = i; j < n; ++j) {
                char c = word.charAt(j);
                if (!isVowel(c)) {
                    break;
                }
                t.add(c);
                if (t.size() == 5) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2062_Count_Vowel_Substrings_of_a_String _tcSol = new Solution2062_Count_Vowel_Substrings_of_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"aeiouu\"");
        try {
            String word = "aeiouu";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countVowelSubstrings(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"unicornarihan\"");
        try {
            String word = "unicornarihan";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countVowelSubstrings(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word = \"cuaieuouac\"");
        try {
            String word = "cuaieuouac";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countVowelSubstrings(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}