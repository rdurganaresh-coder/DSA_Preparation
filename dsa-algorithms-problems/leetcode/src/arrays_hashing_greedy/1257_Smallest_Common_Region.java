package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1257_Smallest_Common_Region {
    public String findSmallestRegion(List<List<String>> regions, String region1, String region2) {
        Map<String, String> g = new HashMap<>();
        for (var r : regions) {
            String x = r.get(0);
            for (String y : r.subList(1, r.size())) {
                g.put(y, x);
            }
        }
        Set<String> s = new HashSet<>();
        for (String x = region1; x != null; x = g.get(x)) {
            s.add(x);
        }
        String x = region2;
        while (g.get(x) != null && !s.contains(x)) {
            x = g.get(x);
        }
        return x;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1257_Smallest_Common_Region _tcSol = new Solution1257_Smallest_Common_Region();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "regions = [[\"Earth\",\"North America\",\"South America\"], [\"North America\",\"United States\",\"Canada\"], [\"United States\",\"New York\",\"Boston\"], [\"Canada\",\"Ontario\",\"Quebec\"], [\"South America\",\"Brazil\"]], region1 = \"Quebec\", region2 = \"New York\"");
        try {
            List<List<String>> regions = LeetCodeUtils.list(LeetCodeUtils.list("Earth", "North America", "South America"), LeetCodeUtils.list("North America", "United States", "Canada"), LeetCodeUtils.list("United States", "New York", "Boston"), LeetCodeUtils.list("Canada", "Ontario", "Quebec"), LeetCodeUtils.list("South America", "Brazil"));
            String region1 = "Quebec";
            String region2 = "New York";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSmallestRegion(regions, region1, region2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"North America\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "regions = [[\"Earth\", \"North America\", \"South America\"],[\"North America\", \"United States\", \"Canada\"],[\"United States\", \"New York\", \"Boston\"],[\"Canada\", \"Ontario\", \"Quebec\"],[\"South America\", \"Brazil\"]], region1 = \"Canada\", region2 = \"South America\"");
        try {
            List<List<String>> regions = LeetCodeUtils.list(LeetCodeUtils.list("Earth", "North America", "South America"), LeetCodeUtils.list("North America", "United States", "Canada"), LeetCodeUtils.list("United States", "New York", "Boston"), LeetCodeUtils.list("Canada", "Ontario", "Quebec"), LeetCodeUtils.list("South America", "Brazil"));
            String region1 = "Canada";
            String region2 = "South America";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSmallestRegion(regions, region1, region2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Earth\"");
        System.out.println();
    }
}
