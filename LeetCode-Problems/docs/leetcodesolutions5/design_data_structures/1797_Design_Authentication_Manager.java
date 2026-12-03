import util.*;

class AuthenticationManager1797 {
    private int t;
    private Map<String, Integer> d = new HashMap<>();

    public AuthenticationManager1797(int timeToLive) {
        t = timeToLive;
    }

    public void generate(String tokenId, int currentTime) {
        d.put(tokenId, currentTime + t);
    }

    public void renew(String tokenId, int currentTime) {
        if (d.getOrDefault(tokenId, 0) <= currentTime) {
            return;
        }
        generate(tokenId, currentTime);
    }

    public int countUnexpiredTokens(int currentTime) {
        int ans = 0;
        for (int exp : d.values()) {
            if (exp > currentTime) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"AuthenticationManager\", \"renew\", \"generate\", \"countUnexpiredTokens\", \"generate\", \"renew\", \"renew\", \"countUnexpiredTokens\"] [[5], [\"aaa\", 1], [\"aaa\", 2], [6], [\"bbb\", 7], [\"aaa\", 8], [\"bbb\", 10], [15]]");
        try {
            AuthenticationManager1797 _o = new AuthenticationManager1797(5);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.renew("aaa", 1);
            _r.add("null");
            _o.generate("aaa", 2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.countUnexpiredTokens(6)));
            _o.generate("bbb", 7);
            _r.add("null");
            _o.renew("aaa", 8);
            _r.add("null");
            _o.renew("bbb", 10);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.countUnexpiredTokens(15)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, 1, null, null, null, 0]");
        System.out.println();
    }
}

/**
 * Your AuthenticationManager1797 object will be instantiated and called as such:
 * AuthenticationManager1797 obj = new AuthenticationManager1797(timeToLive);
 * obj.generate(tokenId,currentTime);
 * obj.renew(tokenId,currentTime);
 * int param_3 = obj.countUnexpiredTokens(currentTime);
 */