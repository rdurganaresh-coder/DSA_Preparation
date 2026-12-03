import util.*;

class Solution1239_Maximum_Length_of_a_Concatenated_String_with_Unique_Characters {
    public int maxLength(List<String> arr) {
        List<Integer> s = new ArrayList<>();
        s.add(0);
        int ans = 0;
        for (var t : arr) {
            int x = 0;
            for (char c : t.toCharArray()) {
                int b = c - 'a';
                if ((x >> b & 1) == 1) {
                    x = 0;
                    break;
                }
                x |= 1 << b;
            }
            if (x > 0) {
                for (int i = s.size() - 1; i >= 0; --i) {
                    int y = s.get(i);
                    if ((x & y) == 0) {
                        s.add(x | y);
                        ans = Math.max(ans, Integer.bitCount(x | y));
                    }
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1239_Maximum_Length_of_a_Concatenated_String_with_Unique_Characters _tcSol = new Solution1239_Maximum_Length_of_a_Concatenated_String_with_Unique_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [\"un\",\"iq\",\"ue\"]");
        try {
            List<String> arr = LeetCodeUtils.list("un", "iq", "ue");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxLength(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [\"cha\",\"r\",\"act\",\"ers\"]");
        try {
            List<String> arr = LeetCodeUtils.list("cha", "r", "act", "ers");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxLength(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "arr = [\"abcdefghijklmnopqrstuvwxyz\"]");
        try {
            List<String> arr = LeetCodeUtils.list("abcdefghijklmnopqrstuvwxyz");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxLength(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "26");
        System.out.println();
    }
}
