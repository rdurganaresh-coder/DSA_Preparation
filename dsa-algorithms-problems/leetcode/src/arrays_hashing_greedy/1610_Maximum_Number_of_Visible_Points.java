package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution1610_Maximum_Number_of_Visible_Points {
    public int visiblePoints(List<List<Integer>> points, int angle, List<Integer> location) {
        List<Double> v = new ArrayList<>();
        int x = location.get(0), y = location.get(1);
        int same = 0;
        for (List<Integer> p : points) {
            int xi = p.get(0), yi = p.get(1);
            if (xi == x && yi == y) {
                ++same;
                continue;
            }
            v.add(Math.atan2(yi - y, xi - x));
        }
        Collections.sort(v);
        int n = v.size();
        for (int i = 0; i < n; ++i) {
            v.add(v.get(i) + 2 * Math.PI);
        }
        int mx = 0;
        Double t = angle * Math.PI / 180;
        for (int i = 0, j = 0; j < 2 * n; ++j) {
            while (i < j && v.get(j) - v.get(i) > t) {
                ++i;
            }
            mx = Math.max(mx, j - i + 1);
        }
        return mx + same;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1610_Maximum_Number_of_Visible_Points _tcSol = new Solution1610_Maximum_Number_of_Visible_Points();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "points = [[2,1],[2,2],[3,3]], angle = 90, location = [1,1]");
        try {
            List<List<Integer>> points = LeetCodeUtils.list(LeetCodeUtils.list(2, 1), LeetCodeUtils.list(2, 2), LeetCodeUtils.list(3, 3));
            int angle = 90;
            List<Integer> location = LeetCodeUtils.list(1, 1);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.visiblePoints(points, angle, location)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "points = [[2,1],[2,2],[3,4],[1,1]], angle = 90, location = [1,1]");
        try {
            List<List<Integer>> points = LeetCodeUtils.list(LeetCodeUtils.list(2, 1), LeetCodeUtils.list(2, 2), LeetCodeUtils.list(3, 4), LeetCodeUtils.list(1, 1));
            int angle = 90;
            List<Integer> location = LeetCodeUtils.list(1, 1);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.visiblePoints(points, angle, location)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "points = [[1,0],[2,1]], angle = 13, location = [1,1]");
        try {
            List<List<Integer>> points = LeetCodeUtils.list(LeetCodeUtils.list(1, 0), LeetCodeUtils.list(2, 1));
            int angle = 13;
            List<Integer> location = LeetCodeUtils.list(1, 1);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.visiblePoints(points, angle, location)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}