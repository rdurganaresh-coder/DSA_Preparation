/*
// Definition for an Interval.
import util.*;

class Interval {
    public int start;
    public int end;

    public Interval() {}

    public Interval(int _start, int _end) {
        start = _start;
        end = _end;
    }
};
*/

class Solution0759_Employee_Free_Time {
    public List<Interval> employeeFreeTime(List<List<Interval>> schedule) {
        List<Interval> intervals = new ArrayList<>();
        for (List<Interval> e : schedule) {
            intervals.addAll(e);
        }

        intervals.sort((a, b) -> a.start == b.start ? a.end - b.end : a.start - b.start);

        List<Interval> merged = new ArrayList<>();
        merged.add(intervals.get(0));
        for (int i = 1; i < intervals.size(); ++i) {
            Interval last = merged.get(merged.size() - 1);
            Interval cur = intervals.get(i);
            if (last.end < cur.start) {
                merged.add(cur);
            } else {
                last.end = Math.max(last.end, cur.end);
            }
        }

        List<Interval> ans = new ArrayList<>();
        for (int i = 1; i < merged.size(); ++i) {
            Interval a = merged.get(i - 1);
            Interval b = merged.get(i);
            ans.add(new Interval(a.end, b.start));
        }

        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0759_Employee_Free_Time _tcSol = new Solution0759_Employee_Free_Time();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "schedule = [[[1,2],[5,6]],[[1,3]],[[4,10]]]");
        try {
            List<List<Interval>> schedule = LeetCodeUtils.list(LeetCodeUtils.list(new Interval(1, 2), new Interval(5, 6)), LeetCodeUtils.list(new Interval(1, 3)), LeetCodeUtils.list(new Interval(4, 10)));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.employeeFreeTime(schedule)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[3,4]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "schedule = [[[1,3],[6,7]],[[2,4]],[[2,5],[9,12]]]");
        try {
            List<List<Interval>> schedule = LeetCodeUtils.list(LeetCodeUtils.list(new Interval(1, 3), new Interval(6, 7)), LeetCodeUtils.list(new Interval(2, 4)), LeetCodeUtils.list(new Interval(2, 5), new Interval(9, 12)));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.employeeFreeTime(schedule)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[5,6],[7,9]]");
        System.out.println();
    }
}
