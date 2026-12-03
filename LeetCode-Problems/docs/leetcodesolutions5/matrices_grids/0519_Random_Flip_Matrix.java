import util.*;

class Solution0519_Random_Flip_Matrix {
    private int m;
    private int n;
    private int total;
    private Random rand = new Random();
    private Map<Integer, Integer> mp = new HashMap<>();

    public Solution0519_Random_Flip_Matrix(int m, int n) {
        this.m = m;
        this.n = n;
        this.total = m * n;
    }

    public int[] flip() {
        int x = rand.nextInt(total--);
        int idx = mp.getOrDefault(x, x);
        mp.put(x, mp.getOrDefault(total, total));
        return new int[] {idx / n, idx % n};
    }

    public void reset() {
        total = m * n;
        mp.clear();
    }

    // ===== Generated test cases (fallback runner: unsupported types (int[] flip(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0519_Random_Flip_Matrix (unsupported types (int[] flip(...)))");
        System.out.println("  Status  : Ready (custom constructor/method required)");
    }
}

/**
 * Your Solution0519_Random_Flip_Matrix object will be instantiated and called as such:
 * Solution0519_Random_Flip_Matrix obj = new Solution0519_Random_Flip_Matrix(m, n);
 * int[] param_1 = obj.flip();
 * obj.reset();
 */