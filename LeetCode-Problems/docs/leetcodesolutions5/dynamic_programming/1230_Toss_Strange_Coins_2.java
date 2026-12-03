import util.*;

class Solution1230_Toss_Strange_Coins_2 {
    public double probabilityOfHeads(double[] prob, int target) {
        double[] f = new double[target + 1];
        f[0] = 1;
        for (double p : prob) {
            for (int j = target; j >= 0; --j) {
                f[j] *= (1 - p);
                if (j > 0) {
                    f[j] += p * f[j - 1];
                }
            }
        }
        return f[target];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1230_Toss_Strange_Coins_2 _tcSol = new Solution1230_Toss_Strange_Coins_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "prob = [0.4], target = 1");
        try {
            double[] prob = new double[]{0.4};
            int target = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.probabilityOfHeads(prob, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0.40000");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "prob = [0.5,0.5,0.5,0.5,0.5], target = 0");
        try {
            double[] prob = new double[]{0.5, 0.5, 0.5, 0.5, 0.5};
            int target = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.probabilityOfHeads(prob, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0.03125");
        System.out.println();
    }
}