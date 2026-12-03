/**
 * Definition for an infinite stream.
 * class InfiniteStream {
 *     public InfiniteStream(int[] bits);
 *     public int next();
 * }
 */
import util.*;

class Solution3023_Find_Pattern_in_Infinite_Stream_I {
    public int findPattern(InfiniteStream infiniteStream, int[] pattern) {
        long a = 0, b = 0;
        int m = pattern.length;
        int half = m >> 1;
        long mask1 = (1L << half) - 1;
        long mask2 = (1L << (m - half)) - 1;
        for (int i = 0; i < half; ++i) {
            a |= (long) pattern[i] << (half - 1 - i);
        }
        for (int i = half; i < m; ++i) {
            b |= (long) pattern[i] << (m - 1 - i);
        }
        long x = 0, y = 0;
        for (int i = 1;; ++i) {
            int v = infiniteStream.next();
            y = y << 1 | v;
            v = (int) ((y >> (m - half)) & 1);
            y &= mask2;
            x = x << 1 | v;
            x &= mask1;
            if (i >= m && a == x && b == y) {
                return i - m;
            }
        }
    }

    // ===== Generated test cases (fallback runner: unsupported types (int findPattern(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution3023_Find_Pattern_in_Infinite_Stream_I (unsupported types (int findPattern(...)))");
        try {
            Solution3023_Find_Pattern_in_Infinite_Stream_I _tcSol = new Solution3023_Find_Pattern_in_Infinite_Stream_I();
            Object _res = _tcSol.findPattern(null, new int[0]);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}