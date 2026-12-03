import util.*;

class FrequencyTracker2671 {
    private Map<Integer, Integer> cnt = new HashMap<>();
    private Map<Integer, Integer> freq = new HashMap<>();

    public FrequencyTracker2671() {
    }

    public void add(int number) {
        freq.merge(cnt.getOrDefault(number, 0), -1, Integer::sum);
        cnt.merge(number, 1, Integer::sum);
        freq.merge(cnt.get(number), 1, Integer::sum);
    }

    public void deleteOne(int number) {
        if (cnt.getOrDefault(number, 0) > 0) {
            freq.merge(cnt.get(number), -1, Integer::sum);
            cnt.merge(number, -1, Integer::sum);
            freq.merge(cnt.get(number), 1, Integer::sum);
        }
    }

    public boolean hasFrequency(int frequency) {
        return freq.getOrDefault(frequency, 0) > 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"FrequencyTracker\", \"add\", \"add\", \"hasFrequency\"] [[], [3], [3], [2]]");
        try {
            FrequencyTracker2671 _o = new FrequencyTracker2671();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.add(3);
            _r.add("null");
            _o.add(3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.hasFrequency(2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, true]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"FrequencyTracker\", \"add\", \"deleteOne\", \"hasFrequency\"] [[], [1], [1], [1]]");
        try {
            FrequencyTracker2671 _o = new FrequencyTracker2671();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.add(1);
            _r.add("null");
            _o.deleteOne(1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.hasFrequency(1)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, false]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "[\"FrequencyTracker\", \"hasFrequency\", \"add\", \"hasFrequency\"] [[], [2], [3], [1]]");
        try {
            FrequencyTracker2671 _o = new FrequencyTracker2671();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.hasFrequency(2)));
            _o.add(3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.hasFrequency(1)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, false, null, true]");
        System.out.println();
    }
}

/**
 * Your FrequencyTracker2671 object will be instantiated and called as such:
 * FrequencyTracker2671 obj = new FrequencyTracker2671();
 * obj.add(number);
 * obj.deleteOne(number);
 * boolean param_3 = obj.hasFrequency(frequency);
 */