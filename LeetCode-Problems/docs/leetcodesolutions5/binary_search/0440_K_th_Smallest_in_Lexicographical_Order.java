import util.*;

class Solution0440_K_th_Smallest_in_Lexicographical_Order {
    private int n;

    public int findKthNumber(int n, int k) {
        this.n = n;
        long curr = 1;
        --k;
        while (k > 0) {
            int cnt = count(curr);
            if (k >= cnt) {
                k -= cnt;
                ++curr;
            } else {
                --k;
                curr *= 10;
            }
        }
        return (int) curr;
    }

    public int count(long curr) {
        long next = curr + 1;
        long cnt = 0;
        while (curr <= n) {
            cnt += Math.min(n - curr + 1, next - curr);
            next *= 10;
            curr *= 10;
        }
        return (int) cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0440_K_th_Smallest_in_Lexicographical_Order _tcSol = new Solution0440_K_th_Smallest_in_Lexicographical_Order();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 13, k = 2");
        try {
            int n = 13;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findKthNumber(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 1, k = 1");
        try {
            int n = 1;
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findKthNumber(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}