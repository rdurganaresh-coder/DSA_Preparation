import util.*;

class UndergroundSystem1396 {
    private Map<Integer, Integer> ts = new HashMap<>();
    private Map<Integer, String> names = new HashMap<>();
    private Map<String, int[]> d = new HashMap<>();

    public UndergroundSystem1396() {
    }

    public void checkIn(int id, String stationName, int t) {
        ts.put(id, t);
        names.put(id, stationName);
    }

    public void checkOut(int id, String stationName, int t) {
        String key = names.get(id) + "-" + stationName;
        int[] v = d.getOrDefault(key, new int[2]);
        v[0] += t - ts.get(id);
        v[1]++;
        d.put(key, v);
    }

    public double getAverageTime(String startStation, String endStation) {
        String key = startStation + "-" + endStation;
        int[] v = d.get(key);
        return (double) v[0] / v[1];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"UndergroundSystem\",\"checkIn\",\"checkIn\",\"checkIn\",\"checkOut\",\"checkOut\",\"checkOut\",\"getAverageTime\",\"getAverageTime\",\"checkIn\",\"getAverageTime\",\"checkOut\",\"getAverageTime\"] [[],[45,\"Leyton\",3],[32,\"Paradise\",8],[27,\"Leyton\",10],[45,\"Waterloo\",15],[27,\"Waterloo\",20],[32,\"Cambridge\",22],[\"Paradise\",\"Cambridge\"],[\"Leyton\",\"Waterloo\"],[10,\"Leyton\",24],[\"Leyton\",\"Waterloo\"],[10,\"Waterloo\",38],[\"Leyton\",\"Waterloo\"]]");
        try {
            UndergroundSystem1396 _o = new UndergroundSystem1396();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.checkIn(45, "Leyton", 3);
            _r.add("null");
            _o.checkIn(32, "Paradise", 8);
            _r.add("null");
            _o.checkIn(27, "Leyton", 10);
            _r.add("null");
            _o.checkOut(45, "Waterloo", 15);
            _r.add("null");
            _o.checkOut(27, "Waterloo", 20);
            _r.add("null");
            _o.checkOut(32, "Cambridge", 22);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getAverageTime("Paradise", "Cambridge")));
            _r.add(LeetCodeUtils.show(_o.getAverageTime("Leyton", "Waterloo")));
            _o.checkIn(10, "Leyton", 24);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getAverageTime("Leyton", "Waterloo")));
            _o.checkOut(10, "Waterloo", 38);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getAverageTime("Leyton", "Waterloo")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,null,null,null,null,null,null,14.00000,11.00000,null,11.00000,null,12.00000]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"UndergroundSystem\",\"checkIn\",\"checkOut\",\"getAverageTime\",\"checkIn\",\"checkOut\",\"getAverageTime\",\"checkIn\",\"checkOut\",\"getAverageTime\"] [[],[10,\"Leyton\",3],[10,\"Paradise\",8],[\"Leyton\",\"Paradise\"],[5,\"Leyton\",10],[5,\"Paradise\",16],[\"Leyton\",\"Paradise\"],[2,\"Leyton\",21],[2,\"Paradise\",30],[\"Leyton\",\"Paradise\"]]");
        try {
            UndergroundSystem1396 _o = new UndergroundSystem1396();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.checkIn(10, "Leyton", 3);
            _r.add("null");
            _o.checkOut(10, "Paradise", 8);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getAverageTime("Leyton", "Paradise")));
            _o.checkIn(5, "Leyton", 10);
            _r.add("null");
            _o.checkOut(5, "Paradise", 16);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getAverageTime("Leyton", "Paradise")));
            _o.checkIn(2, "Leyton", 21);
            _r.add("null");
            _o.checkOut(2, "Paradise", 30);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getAverageTime("Leyton", "Paradise")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,null,null,5.00000,null,null,5.50000,null,null,6.66667]");
        System.out.println();
    }
}

/**
 * Your UndergroundSystem1396 object will be instantiated and called as such:
 * UndergroundSystem1396 obj = new UndergroundSystem1396();
 * obj.checkIn(id,stationName,t);
 * obj.checkOut(id,stationName,t);
 * double param_3 = obj.getAverageTime(startStation,endStation);
 */