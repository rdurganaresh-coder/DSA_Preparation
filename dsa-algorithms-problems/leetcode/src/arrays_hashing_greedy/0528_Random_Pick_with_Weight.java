package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import java.util.Random;

class Solution0528_Random_Pick_with_Weight {
    private int[] s;
    private Random random = new Random();

    public Solution0528_Random_Pick_with_Weight(int[] w) {
        int n = w.length;
        s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + w[i];
        }
    }

    public int pickIndex() {
        int x = 1 + random.nextInt(s[s.length - 1]);
        int left = 1, right = s.length - 1;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (s[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left - 1;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int pickIndex(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0528_Random_Pick_with_Weight (unsupported types (int pickIndex(...)))");
        System.out.println("  Status  : Ready (custom constructor/method required)");
    }
}

/**
 * Your Solution0528_Random_Pick_with_Weight object will be instantiated and called as such:
 * Solution0528_Random_Pick_with_Weight obj = new Solution0528_Random_Pick_with_Weight(w);
 * int param_1 = obj.pickIndex();
 */