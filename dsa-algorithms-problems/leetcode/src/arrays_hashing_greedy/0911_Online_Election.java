package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class TopVotedCandidate0911 {
    private int[] times;
    private int[] wins;

    public TopVotedCandidate0911(int[] persons, int[] times) {
        int n = persons.length;
        wins = new int[n];
        this.times = times;
        int[] cnt = new int[n];
        int cur = 0;
        for (int i = 0; i < n; ++i) {
            int p = persons[i];
            ++cnt[p];
            if (cnt[cur] <= cnt[p]) {
                cur = p;
            }
            wins[i] = cur;
        }
    }

    public int q(int t) {
        int i = Arrays.binarySearch(times, t + 1);
        i = i < 0 ? -i - 2 : i - 1;
        return wins[i];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"TopVotedCandidate\", \"q\", \"q\", \"q\", \"q\", \"q\", \"q\"] [[[0, 1, 1, 0, 0, 1, 0], [0, 5, 10, 15, 20, 25, 30]], [3], [12], [25], [15], [24], [8]]");
        try {
            TopVotedCandidate0911 _o = new TopVotedCandidate0911(new int[]{0, 1, 1, 0, 0, 1, 0}, new int[]{0, 5, 10, 15, 20, 25, 30});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.q(3)));
            _r.add(LeetCodeUtils.show(_o.q(12)));
            _r.add(LeetCodeUtils.show(_o.q(25)));
            _r.add(LeetCodeUtils.show(_o.q(15)));
            _r.add(LeetCodeUtils.show(_o.q(24)));
            _r.add(LeetCodeUtils.show(_o.q(8)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 0, 1, 1, 0, 0, 1]");
        System.out.println();
    }
}

/**
 * Your TopVotedCandidate0911 object will be instantiated and called as such:
 * TopVotedCandidate0911 obj = new TopVotedCandidate0911(persons, times);
 * int param_1 = obj.q(t);
 */