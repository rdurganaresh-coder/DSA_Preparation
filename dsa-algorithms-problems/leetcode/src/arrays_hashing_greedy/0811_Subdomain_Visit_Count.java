package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution0811_Subdomain_Visit_Count {
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> cnt = new HashMap<>();
        for (String s : cpdomains) {
            int i = s.indexOf(" ");
            int v = Integer.parseInt(s.substring(0, i));
            for (; i < s.length(); ++i) {
                if (s.charAt(i) == ' ' || s.charAt(i) == '.') {
                    String t = s.substring(i + 1);
                    cnt.put(t, cnt.getOrDefault(t, 0) + v);
                }
            }
        }
        List<String> ans = new ArrayList<>();
        for (var e : cnt.entrySet()) {
            ans.add(e.getValue() + " " + e.getKey());
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0811_Subdomain_Visit_Count _tcSol = new Solution0811_Subdomain_Visit_Count();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "cpdomains = [\"9001 discuss.leetcode.com\"]");
        try {
            String[] cpdomains = new String[]{"9001 discuss.leetcode.com"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subdomainVisits(cpdomains)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"9001 leetcode.com\",\"9001 discuss.leetcode.com\",\"9001 com\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "cpdomains = [\"900 google.mail.com\", \"50 yahoo.com\", \"1 intel.mail.com\", \"5 wiki.org\"]");
        try {
            String[] cpdomains = new String[]{"900 google.mail.com", "50 yahoo.com", "1 intel.mail.com", "5 wiki.org"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subdomainVisits(cpdomains)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"901 mail.com\",\"50 yahoo.com\",\"900 google.mail.com\",\"5 wiki.org\",\"5 org\",\"1 intel.mail.com\",\"951 com\"]");
        System.out.println();
    }
}