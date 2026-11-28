package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0478_Generate_Random_Point_in_a_Circle {
    double r, cx, cy;

    public Solution0478_Generate_Random_Point_in_a_Circle(double radius, double x_center, double y_center) {
        r = radius;
        cx = x_center;
        cy = y_center;
    }

    public double[] randPoint() {
        double d = r * Math.sqrt(Math.random());
        double a = 2 * Math.PI * Math.random();
        return new double[] {cx + d * Math.cos(a), cy + d * Math.sin(a)};
    }

    // ===== Generated test cases (fallback runner: unsupported types (double[] randPoint(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0478_Generate_Random_Point_in_a_Circle (unsupported types (double[] randPoint(...)))");
        System.out.println("  Status  : Ready (custom constructor/method required)");
    }
}

/**
 * Your Solution0478_Generate_Random_Point_in_a_Circle object will be instantiated and called as such:
 * Solution0478_Generate_Random_Point_in_a_Circle obj = new Solution0478_Generate_Random_Point_in_a_Circle(radius, x_center, y_center);
 * double[] param_1 = obj.randPoint();
 */
