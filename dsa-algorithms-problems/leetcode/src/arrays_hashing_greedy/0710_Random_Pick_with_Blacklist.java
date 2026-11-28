package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import java.util.HashMap;
import java.util.Map;
import java.util.Random;

class Solution0710_Random_Pick_with_Blacklist {
    private Map<Integer, Integer> d = new HashMap<>();
    private Random rand = new Random();
    private int k;

    public Solution0710_Random_Pick_with_Blacklist(int n, int[] blacklist) {
        k = n - blacklist.length;
        int i = k;
        Set<Integer> black = new HashSet<>();
        for (int b : blacklist) {
            black.add(b);
        }
        for (int b : blacklist) {
            if (b < k) {
                while (black.contains(i)) {
                    ++i;
                }
                d.put(b, i++);
            }
        }
    }

    public int pick() {
        int x = rand.nextInt(k);
        return d.getOrDefault(x, x);
    }

    // ===== Generated test cases (fallback runner: unsupported types (int pick(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0710_Random_Pick_with_Blacklist (unsupported types (int pick(...)))");
        System.out.println("  Status  : Ready (custom constructor/method required)");
    }
}

/**
 * Your Solution0710_Random_Pick_with_Blacklist object will be instantiated and called as such:
 * Solution0710_Random_Pick_with_Blacklist obj = new Solution0710_Random_Pick_with_Blacklist(n, blacklist);
 * int param_1 = obj.pick();
 */