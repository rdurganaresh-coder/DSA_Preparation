package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0332_Reconstruct_Itinerary {
    private Map<String, List<String>> g = new HashMap<>();
    private List<String> ans = new ArrayList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        Collections.sort(tickets, (a, b) -> b.get(1).compareTo(a.get(1)));
        for (List<String> ticket : tickets) {
            g.computeIfAbsent(ticket.get(0), k -> new ArrayList<>()).add(ticket.get(1));
        }
        dfs("JFK");
        Collections.reverse(ans);
        return ans;
    }

    private void dfs(String f) {
        while (g.containsKey(f) && !g.get(f).isEmpty()) {
            String t = g.get(f).remove(g.get(f).size() - 1);
            dfs(t);
        }
        ans.add(f);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0332_Reconstruct_Itinerary _tcSol = new Solution0332_Reconstruct_Itinerary();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "tickets = [[\"MUC\",\"LHR\"],[\"JFK\",\"MUC\"],[\"SFO\",\"SJC\"],[\"LHR\",\"SFO\"]]");
        try {
            List<List<String>> tickets = LeetCodeUtils.list(LeetCodeUtils.list("MUC", "LHR"), LeetCodeUtils.list("JFK", "MUC"), LeetCodeUtils.list("SFO", "SJC"), LeetCodeUtils.list("LHR", "SFO"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findItinerary(tickets)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"JFK\",\"MUC\",\"LHR\",\"SFO\",\"SJC\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "tickets = [[\"JFK\",\"SFO\"],[\"JFK\",\"ATL\"],[\"SFO\",\"ATL\"],[\"ATL\",\"JFK\"],[\"ATL\",\"SFO\"]]");
        try {
            List<List<String>> tickets = LeetCodeUtils.list(LeetCodeUtils.list("JFK", "SFO"), LeetCodeUtils.list("JFK", "ATL"), LeetCodeUtils.list("SFO", "ATL"), LeetCodeUtils.list("ATL", "JFK"), LeetCodeUtils.list("ATL", "SFO"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findItinerary(tickets)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"JFK\",\"ATL\",\"JFK\",\"SFO\",\"ATL\",\"SFO\"]");
        System.out.println();
    }
}