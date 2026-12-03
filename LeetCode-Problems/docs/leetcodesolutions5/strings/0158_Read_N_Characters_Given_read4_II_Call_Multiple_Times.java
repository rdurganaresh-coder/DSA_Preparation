/**
 * The read4 API is defined in the parent class Reader4.
 *     int read4(char[] buf4);
 */

import util.*;

class Solution0158_Read_N_Characters_Given_read4_II_Call_Multiple_Times extends Reader4 {
    private char[] buf4 = new char[4];
    private int i;
    private int size;

    /**
     * @param buf Destination buffer
     * @param n   Number of characters to read
     * @return    The number of actual characters read
     */
    public int read(char[] buf, int n) {
        int j = 0;
        while (j < n) {
            if (i == size) {
                size = read4(buf4);
                i = 0;
                if (size == 0) {
                    break;
                }
            }
            while (j < n && i < size) {
                buf[j++] = buf4[i++];
            }
        }
        return j;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int read(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0158_Read_N_Characters_Given_read4_II_Call_Multiple_Times (unsupported types (int read(...)))");
        try {
            Solution0158_Read_N_Characters_Given_read4_II_Call_Multiple_Times _tcSol = new Solution0158_Read_N_Characters_Given_read4_II_Call_Multiple_Times();
            Object _res = _tcSol.read(new char[0], 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}