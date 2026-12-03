import util.*;

class Leaderboard1244 {
    private Map<Integer, Integer> d = new HashMap<>();
    private TreeMap<Integer, Integer> rank = new TreeMap<>((a, b) -> b - a);

    public Leaderboard1244() {
    }

    public void addScore(int playerId, int score) {
        d.merge(playerId, score, Integer::sum);
        int newScore = d.get(playerId);
        if (newScore != score) {
            rank.merge(newScore - score, -1, Integer::sum);
        }
        rank.merge(newScore, 1, Integer::sum);
    }

    public int top(int K) {
        int ans = 0;
        for (var e : rank.entrySet()) {
            int score = e.getKey(), cnt = e.getValue();
            cnt = Math.min(cnt, K);
            ans += score * cnt;
            K -= cnt;
            if (K == 0) {
                break;
            }
        }
        return ans;
    }

    public void reset(int playerId) {
        int score = d.remove(playerId);
        if (rank.merge(score, -1, Integer::sum) == 0) {
            rank.remove(score);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Leaderboard\",\"addScore\",\"addScore\",\"addScore\",\"addScore\",\"addScore\",\"top\",\"reset\",\"reset\",\"addScore\",\"top\"] [[],[1,73],[2,56],[3,39],[4,51],[5,4],[1],[1],[2],[2,51],[3]]");
        try {
            Leaderboard1244 _o = new Leaderboard1244();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.addScore(1, 73);
            _r.add("null");
            _o.addScore(2, 56);
            _r.add("null");
            _o.addScore(3, 39);
            _r.add("null");
            _o.addScore(4, 51);
            _r.add("null");
            _o.addScore(5, 4);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.top(1)));
            _o.reset(1);
            _r.add("null");
            _o.reset(2);
            _r.add("null");
            _o.addScore(2, 51);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.top(3)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,null,null,null,null,null,73,null,null,null,141]");
        System.out.println();
    }
}

/**
 * Your Leaderboard1244 object will be instantiated and called as such:
 * Leaderboard1244 obj = new Leaderboard1244();
 * obj.addScore(playerId,score);
 * int param_2 = obj.top(K);
 * obj.reset(playerId);
 */