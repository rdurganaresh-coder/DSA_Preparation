import util.*;

import java.util.regex.Pattern;

class Solution2788_Split_Strings_by_Separator {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> ans = new ArrayList<>();
        for (var w : words) {
            for (var s : w.split(Pattern.quote(String.valueOf(separator)))) {
                if (s.length() > 0) {
                    ans.add(s);
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2788_Split_Strings_by_Separator _tcSol = new Solution2788_Split_Strings_by_Separator();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "words = [\"one.two.three\",\"four.five\",\"six\"], separator = \".\"");
        try {
            List<String> words = LeetCodeUtils.list("one.two.three", "four.five", "six");
            char separator = '.';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitWordsBySeparator(words, separator)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"one\",\"two\",\"three\",\"four\",\"five\",\"six\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "words = [\"$easy$\",\"$problem$\"], separator = \"$\"");
        try {
            List<String> words = LeetCodeUtils.list("$easy$", "$problem$");
            char separator = '$';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitWordsBySeparator(words, separator)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"easy\",\"problem\"]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "words = [\"|||\"], separator = \"|\"");
        try {
            List<String> words = LeetCodeUtils.list("|||");
            char separator = '|';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitWordsBySeparator(words, separator)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}