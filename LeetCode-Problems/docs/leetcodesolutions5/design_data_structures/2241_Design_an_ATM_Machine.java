import util.*;

class ATM2241 {
    private int[] d = {20, 50, 100, 200, 500};
    private int m = d.length;
    private long[] cnt = new long[5];

    public ATM2241() {
    }

    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < banknotesCount.length; ++i) {
            cnt[i] += banknotesCount[i];
        }
    }

    public int[] withdraw(int amount) {
        int[] ans = new int[m];
        for (int i = m - 1; i >= 0; --i) {
            ans[i] = (int) Math.min(amount / d[i], cnt[i]);
            amount -= ans[i] * d[i];
        }
        if (amount > 0) {
            return new int[] {-1};
        }
        for (int i = 0; i < m; ++i) {
            cnt[i] -= ans[i];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"ATM\", \"deposit\", \"withdraw\", \"deposit\", \"withdraw\", \"withdraw\"] [[], [[0,0,1,2,1]], [600], [[0,1,0,1,1]], [600], [550]]");
        try {
            ATM2241 _o = new ATM2241();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.deposit(new int[]{0, 0, 1, 2, 1});
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.withdraw(600)));
            _o.deposit(new int[]{0, 1, 0, 1, 1});
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.withdraw(600)));
            _r.add(LeetCodeUtils.show(_o.withdraw(550)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, [0,0,1,0,1], null, [-1], [0,1,0,0,1]]");
        System.out.println();
    }
}

/**
 * Your ATM2241 object will be instantiated and called as such:
 * ATM2241 obj = new ATM2241();
 * obj.deposit(banknotesCount);
 * int[] param_2 = obj.withdraw(amount);
 */
