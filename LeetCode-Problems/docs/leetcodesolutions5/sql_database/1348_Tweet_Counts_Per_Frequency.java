import util.*;

class TweetCounts1348 {
    private Map<String, TreeMap<Integer, Integer>> data = new HashMap<>();

    public TweetCounts1348() {
    }

    public void recordTweet(String tweetName, int time) {
        data.putIfAbsent(tweetName, new TreeMap<>());
        var tm = data.get(tweetName);
        tm.put(time, tm.getOrDefault(time, 0) + 1);
    }

    public List<Integer> getTweetCountsPerFrequency(
        String freq, String tweetName, int startTime, int endTime) {
        int f = 60;
        if ("hour".equals(freq)) {
            f = 3600;
        } else if ("day".equals(freq)) {
            f = 86400;
        }
        var tm = data.get(tweetName);
        List<Integer> ans = new ArrayList<>();
        for (int i = startTime; i <= endTime; i += f) {
            int s = 0;
            int end = Math.min(i + f, endTime + 1);
            for (int v : tm.subMap(i, end).values()) {
                s += v;
            }
            ans.add(s);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"TweetCounts\",\"recordTweet\",\"recordTweet\",\"recordTweet\",\"getTweetCountsPerFrequency\",\"getTweetCountsPerFrequency\",\"recordTweet\",\"getTweetCountsPerFrequency\"] [[],[\"tweet3\",0],[\"tweet3\",60],[\"tweet3\",10],[\"minute\",\"tweet3\",0,59],[\"minute\",\"tweet3\",0,60],[\"tweet3\",120],[\"hour\",\"tweet3\",0,210]]");
        try {
            TweetCounts1348 _o = new TweetCounts1348();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.recordTweet("tweet3", 0);
            _r.add("null");
            _o.recordTweet("tweet3", 60);
            _r.add("null");
            _o.recordTweet("tweet3", 10);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getTweetCountsPerFrequency("minute", "tweet3", 0, 59)));
            _r.add(LeetCodeUtils.show(_o.getTweetCountsPerFrequency("minute", "tweet3", 0, 60)));
            _o.recordTweet("tweet3", 120);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getTweetCountsPerFrequency("hour", "tweet3", 0, 210)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,null,null,null,[2],[2,1],null,[4]]");
        System.out.println();
    }
}

/**
 * Your TweetCounts1348 object will be instantiated and called as such:
 * TweetCounts1348 obj = new TweetCounts1348();
 * obj.recordTweet(tweetName,time);
 * List<Integer> param_2 = obj.getTweetCountsPerFrequency(freq,tweetName,startTime,endTime);
 */