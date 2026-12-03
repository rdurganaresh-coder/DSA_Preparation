import util.*;

class Solution2002_Maximum_Product_of_the_Length_of_Two_Palindromic_Subsequences {
    public int maxProduct(String s) {
        int n = s.length();
        boolean[] p = new boolean[1 << n];
        Arrays.fill(p, true);
        for (int k = 1; k < 1 << n; ++k) {
            for (int i = 0, j = n - 1; i < n; ++i, --j) {
                while (i < j && (k >> i & 1) == 0) {
                    ++i;
                }
                while (i < j && (k >> j & 1) == 0) {
                    --j;
                }
                if (i < j && s.charAt(i) != s.charAt(j)) {
                    p[k] = false;
                    break;
                }
            }
        }
        int ans = 0;
        for (int i = 1; i < 1 << n; ++i) {
            if (p[i]) {
                int a = Integer.bitCount(i);
                int mx = ((1 << n) - 1) ^ i;
                for (int j = mx; j > 0; j = (j - 1) & mx) {
                    if (p[j]) {
                        int b = Integer.bitCount(j);
                        ans = Math.max(ans, a * b);
                    }
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2002_Maximum_Product_of_the_Length_of_Two_Palindromic_Subsequences _tcSol = new Solution2002_Maximum_Product_of_the_Length_of_Two_Palindromic_Subsequences();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"leetcodecom\"");
        try {
            String s = "leetcodecom";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"bb\"");
        try {
            String s = "bb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"accbcaxxcxx\"");
        try {
            String s = "accbcaxxcxx";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "25");
        System.out.println();
    }
}