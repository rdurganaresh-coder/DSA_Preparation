package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1079_Letter_Tile_Possibilities {
    public int numTilePossibilities(String tiles) {
        int[] cnt = new int[26];
        for (char c : tiles.toCharArray()) {
            ++cnt[c - 'A'];
        }
        return dfs(cnt);
    }

    private int dfs(int[] cnt) {
        int res = 0;
        for (int i = 0; i < cnt.length; ++i) {
            if (cnt[i] > 0) {
                ++res;
                --cnt[i];
                res += dfs(cnt);
                ++cnt[i];
            }
        }
        return res;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1079_Letter_Tile_Possibilities _tcSol = new Solution1079_Letter_Tile_Possibilities();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "tiles = \"AAB\"");
        try {
            String tiles = "AAB";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numTilePossibilities(tiles)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "tiles = \"AAABBC\"");
        try {
            String tiles = "AAABBC";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numTilePossibilities(tiles)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "188");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "tiles = \"V\"");
        try {
            String tiles = "V";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numTilePossibilities(tiles)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}