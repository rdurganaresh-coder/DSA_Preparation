import util.*;

class Solution0443_String_Compression {
    public int compress(char[] chars) {
        int k = 0, n = chars.length;
        for (int i = 0, j = i + 1; i < n;) {
            while (j < n && chars[j] == chars[i]) {
                ++j;
            }
            chars[k++] = chars[i];
            if (j - i > 1) {
                String cnt = String.valueOf(j - i);
                for (char c : cnt.toCharArray()) {
                    chars[k++] = c;
                }
            }
            i = j;
        }
        return k;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0443_String_Compression _tcSol = new Solution0443_String_Compression();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "chars = [\"a\",\"a\",\"b\",\"b\",\"c\",\"c\",\"c\"]");
        try {
            char[] chars = new char[]{'a', 'a', 'b', 'b', 'c', 'c', 'c'};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.compress(chars)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "chars = [\"a\"]");
        try {
            char[] chars = new char[]{'a'};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.compress(chars)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "chars = [\"a\",\"b\",\"b\",\"b\",\"b\",\"b\",\"b\",\"b\",\"b\",\"b\",\"b\",\"b\",\"b\"]");
        try {
            char[] chars = new char[]{'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b'};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.compress(chars)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}