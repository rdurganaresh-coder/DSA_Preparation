package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;

import java.util.*;

/**
 * // This is the HtmlParser's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface HtmlParser {
 *     public List<String> getUrls(String url) {}
 * }
 */
// 1. Fixed HtmlParser interface (removed invalid `{}` body from LeetCode's comment stub)
interface HtmlParser {
    public List<String> getUrls(String url);
}

// 2. Concrete HtmlParser implementation built from LeetCode's `urls` and `edges` inputs
class HtmlParserImpl implements HtmlParser {
    private final Map<String, List<String>> graph = new HashMap<>();

    public HtmlParserImpl(String[] urls, int[][] edges) {
        for (String url : urls) {
            graph.put(url, new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(urls[edge[0]]).add(urls[edge[1]]);
        }
    }

    @Override
    public List<String> getUrls(String url) {
        return graph.getOrDefault(url, List.of());
    }
}


class Solution1236_Web_Crawler {
    private Set<String> ans;

    public List<String> crawl(String startUrl, HtmlParser htmlParser) {
        ans = new HashSet<>();
        dfs(startUrl, htmlParser);
        return new ArrayList<>(ans);
    }

    private void dfs(String url, HtmlParser htmlParser) {
        if (ans.contains(url)) {
            return;
        }
        ans.add(url);
        for (String next : htmlParser.getUrls(url)) {
            if (host(next).equals(host(url))) {
                dfs(next, htmlParser);
            }
        }
    }

    private String host(String url) {
        url = url.substring(7);
        return url.split("/")[0];
    }

    // ===== Generated test cases (fallback runner: unsupported types (List<String> crawl(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1236_Web_Crawler (unsupported types (List<String> crawl(...)))");
        try {
            Solution1236_Web_Crawler _tcSol = new Solution1236_Web_Crawler();
            Object _res = _tcSol.crawl("", null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}