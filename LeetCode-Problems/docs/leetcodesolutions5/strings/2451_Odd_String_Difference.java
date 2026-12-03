import util.*;

class Solution2451_Odd_String_Difference {
    public String oddString(String[] words) {
        var d = new HashMap<String, List<String>>();
        for (var s : words) {
            int m = s.length();
            var cs = new char[m - 1];
            for (int i = 0; i < m - 1; ++i) {
                cs[i] = (char) (s.charAt(i + 1) - s.charAt(i));
            }
            var t = String.valueOf(cs);
            d.putIfAbsent(t, new ArrayList<>());
            d.get(t).add(s);
        }
        for (var ss : d.values()) {
            if (ss.size() == 1) {
                return ss.get(0);
            }
        }
        return "";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2451_Odd_String_Difference _tcSol = new Solution2451_Odd_String_Difference();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "words = [\"adc\",\"wzy\",\"abc\"]");
        try {
            String[] words = new String[]{"adc", "wzy", "abc"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.oddString(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abc\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "words = [\"aaa\",\"bob\",\"ccc\",\"ddd\"]");
        try {
            String[] words = new String[]{"aaa", "bob", "ccc", "ddd"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.oddString(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"bob\"");
        System.out.println();
    }
}