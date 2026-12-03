/**
 * The read4 API is defined in the parent class Reader4.
 *     int read4(char[] buf4);
 */

import util.*;

class Solution0157_Read_N_Characters_Given_Read4 extends Reader4 {
    /**
     * @param buf Destination buffer
     * @param n   Number of characters to read
     * @return    The number of actual characters read
     */
    public int read(char[] buf, int n) {
        char[] buf4 = new char[4];
        int i = 0, v = 5;
        while (v >= 4) {
            v = read4(buf4);
            for (int j = 0; j < v; ++j) {
                buf[i++] = buf4[j];
                if (i >= n) {
                    return n;
                }
            }
        }
        return i;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int read(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0157_Read_N_Characters_Given_Read4 (unsupported types (int read(...)))");
        try {
            Solution0157_Read_N_Characters_Given_Read4 _tcSol = new Solution0157_Read_N_Characters_Given_Read4();
            Object _res = _tcSol.read(new char[0], 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}