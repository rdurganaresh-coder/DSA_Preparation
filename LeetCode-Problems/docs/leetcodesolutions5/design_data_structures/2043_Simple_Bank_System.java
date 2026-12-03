import util.*;

class Bank2043 {
    private long[] balance;
    private int n;

    public Bank2043(long[] balance) {
        this.balance = balance;
        this.n = balance.length;
    }

    public boolean transfer(int account1, int account2, long money) {
        if (account1 > n || account2 > n || balance[account1 - 1] < money) {
            return false;
        }
        balance[account1 - 1] -= money;
        balance[account2 - 1] += money;
        return true;
    }

    public boolean deposit(int account, long money) {
        if (account > n) {
            return false;
        }
        balance[account - 1] += money;
        return true;
    }

    public boolean withdraw(int account, long money) {
        if (account > n || balance[account - 1] < money) {
            return false;
        }
        balance[account - 1] -= money;
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Bank\", \"withdraw\", \"transfer\", \"deposit\", \"transfer\", \"withdraw\"] [[[10, 100, 20, 50, 30]], [3, 10], [5, 1, 20], [5, 20], [3, 4, 15], [10, 50]]");
        try {
            Bank2043 _o = new Bank2043(new long[]{10L, 100L, 20L, 50L, 30L});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.withdraw(3, 10L)));
            _r.add(LeetCodeUtils.show(_o.transfer(5, 1, 20L)));
            _r.add(LeetCodeUtils.show(_o.deposit(5, 20L)));
            _r.add(LeetCodeUtils.show(_o.transfer(3, 4, 15L)));
            _r.add(LeetCodeUtils.show(_o.withdraw(10, 50L)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, true, true, false, false]");
        System.out.println();
    }
}

/**
 * Your Bank2043 object will be instantiated and called as such:
 * Bank2043 obj = new Bank2043(balance);
 * boolean param_1 = obj.transfer(account1,account2,money);
 * boolean param_2 = obj.deposit(account,money);
 * boolean param_3 = obj.withdraw(account,money);
 */