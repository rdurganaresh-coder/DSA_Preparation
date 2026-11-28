package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.*;

class Solution1311_Get_Watched_Videos_by_Your_Friends {
    public List<String> watchedVideosByFriends(
        List<List<String>> watchedVideos, int[][] friends, int id, int level) {
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(id);
        int n = friends.length;
        boolean[] vis = new boolean[n];
        vis[id] = true;
        while (level-- > 0) {
            for (int k = q.size(); k > 0; --k) {
                int i = q.poll();
                for (int j : friends[i]) {
                    if (!vis[j]) {
                        vis[j] = true;
                        q.offer(j);
                    }
                }
            }
        }
        Map<String, Integer> cnt = new HashMap<>();
        for (int i : q) {
            for (var v : watchedVideos.get(i)) {
                cnt.merge(v, 1, Integer::sum);
            }
        }
        List<String> ans = new ArrayList<>(cnt.keySet());
        ans.sort((a, b) -> {
            int x = cnt.get(a), y = cnt.get(b);
            return x == y ? a.compareTo(b) : Integer.compare(x, y);
        });
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1311_Get_Watched_Videos_by_Your_Friends _tcSol = new Solution1311_Get_Watched_Videos_by_Your_Friends();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "watchedVideos = [[\"A\",\"B\"],[\"C\"],[\"B\",\"C\"],[\"D\"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 1");
        try {
            List<List<String>> watchedVideos = LeetCodeUtils.list(LeetCodeUtils.list("A", "B"), LeetCodeUtils.list("C"), LeetCodeUtils.list("B", "C"), LeetCodeUtils.list("D"));
            int[][] friends = new int[][]{new int[]{1, 2}, new int[]{0, 3}, new int[]{0, 3}, new int[]{1, 2}};
            int id = 0;
            int level = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.watchedVideosByFriends(watchedVideos, friends, id, level)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"B\",\"C\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "watchedVideos = [[\"A\",\"B\"],[\"C\"],[\"B\",\"C\"],[\"D\"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 2");
        try {
            List<List<String>> watchedVideos = LeetCodeUtils.list(LeetCodeUtils.list("A", "B"), LeetCodeUtils.list("C"), LeetCodeUtils.list("B", "C"), LeetCodeUtils.list("D"));
            int[][] friends = new int[][]{new int[]{1, 2}, new int[]{0, 3}, new int[]{0, 3}, new int[]{1, 2}};
            int id = 0;
            int level = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.watchedVideosByFriends(watchedVideos, friends, id, level)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"D\"]");
        System.out.println();
    }
}
