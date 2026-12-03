import util.*;

class Cashier1357 {
    private int i;
    private int n;
    private int discount;
    private Map<Integer, Integer> d;

    public Cashier1357(int n, int discount, int[] products, int[] prices) {
        this.i = 0;
        this.n = n;
        this.discount = discount;
        this.d = new HashMap<>();
        for (int j = 0; j < products.length; j++) {
            this.d.put(products[j], prices[j]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        this.i = (this.i + 1) % this.n;
        double x = 0;
        for (int j = 0; j < product.length; j++) {
            x += this.d.get(product[j]) * amount[j];
        }
        if (this.i == 0) {
            return x - (this.discount * x) / 100.0;
        }
        return x;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Cashier\",\"getBill\",\"getBill\",\"getBill\",\"getBill\",\"getBill\",\"getBill\",\"getBill\"] [[3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]],[[1,2],[1,2]],[[3,7],[10,10]],[[1,2,3,4,5,6,7],[1,1,1,1,1,1,1]],[[4],[10]],[[7,3],[10,10]],[[7,5,3,1,6,4,2],[10,10,10,9,9,9,7]],[[2,3,5],[5,3,2]]]");
        try {
            Cashier1357 _o = new Cashier1357(3, 50, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{100, 200, 300, 400, 300, 200, 100});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getBill(new int[]{1, 2}, new int[]{1, 2})));
            _r.add(LeetCodeUtils.show(_o.getBill(new int[]{3, 7}, new int[]{10, 10})));
            _r.add(LeetCodeUtils.show(_o.getBill(new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 1, 1, 1, 1, 1, 1})));
            _r.add(LeetCodeUtils.show(_o.getBill(new int[]{4}, new int[]{10})));
            _r.add(LeetCodeUtils.show(_o.getBill(new int[]{7, 3}, new int[]{10, 10})));
            _r.add(LeetCodeUtils.show(_o.getBill(new int[]{7, 5, 3, 1, 6, 4, 2}, new int[]{10, 10, 10, 9, 9, 9, 7})));
            _r.add(LeetCodeUtils.show(_o.getBill(new int[]{2, 3, 5}, new int[]{5, 3, 2})));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,500.0,4000.0,800.0,4000.0,4000.0,7350.0,2500.0]");
        System.out.println();
    }
}

/**
 * Your Cashier1357 object will be instantiated and called as such:
 * Cashier1357 obj = new Cashier1357(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */