import util.*;

class LogSystem0635 {
    private List<Log0635> logs = new ArrayList<>();
    private Map<String, Integer> d = new HashMap<>();

    public LogSystem0635() {
        d.put("Year", 4);
        d.put("Month", 7);
        d.put("Day", 10);
        d.put("Hour", 13);
        d.put("Minute", 16);
        d.put("Second", 19);
    }

    public void put(int id, String timestamp) {
        logs.add(new Log0635(id, timestamp));
    }

    public List<Integer> retrieve(String start, String end, String granularity) {
        List<Integer> ans = new ArrayList<>();
        int i = d.get(granularity);
        String s = start.substring(0, i);
        String e = end.substring(0, i);
        for (var log : logs) {
            String t = log.ts.substring(0, i);
            if (s.compareTo(t) <= 0 && t.compareTo(e) <= 0) {
                ans.add(log.id);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"LogSystem\", \"put\", \"put\", \"put\", \"retrieve\", \"retrieve\"] [[], [1, \"2017:01:01:23:59:59\"], [2, \"2017:01:01:22:59:59\"], [3, \"2016:01:01:00:00:00\"], [\"2016:01:01:01:01:01\", \"2017:01:01:23:00:00\", \"Year\"], [\"2016:01:01:01:01:01\", \"2017:01:01:23:00:00\", \"Hour\"]]");
        try {
            LogSystem0635 _o = new LogSystem0635();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.put(1, "2017:01:01:23:59:59");
            _r.add("null");
            _o.put(2, "2017:01:01:22:59:59");
            _r.add("null");
            _o.put(3, "2016:01:01:00:00:00");
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.retrieve("2016:01:01:01:01:01", "2017:01:01:23:00:00", "Year")));
            _r.add(LeetCodeUtils.show(_o.retrieve("2016:01:01:01:01:01", "2017:01:01:23:00:00", "Hour")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, [3, 2, 1], [2, 1]]");
        System.out.println();
    }
}

class Log0635 {
    int id;
    String ts;

    Log0635(int id, String ts) {
        this.id = id;
        this.ts = ts;
    }
}

/**
 * Your LogSystem0635 object will be instantiated and called as such:
 * LogSystem0635 obj = new LogSystem0635();
 * obj.put(id,timestamp);
 * List<Integer> param_2 = obj.retrieve(start,end,granularity);
 */