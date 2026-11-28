package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Codec0535 {
    private Map<String, String> m = new HashMap<>();
    private int idx = 0;
    private String domain = "https://tinyurl.com/";

    // Encodes a URL to a shortened URL.
    public String encode(String longUrl) {
        String v = String.valueOf(++idx);
        m.put(v, longUrl);
        return domain + v;
    }

    // Decodes a shortened URL to its original URL.
    public String decode(String shortUrl) {
        int i = shortUrl.lastIndexOf('/') + 1;
        return m.get(shortUrl.substring(i));
    }

    // ===== Generated test cases (fallback runner: design problem with custom inputs) =====
    public static void main(String[] args) {
        System.out.println("Running Codec0535 (design problem with custom inputs)");
        try {
            Codec0535 _tcSol = new Codec0535();
            Object _res = _tcSol.encode("");
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}

// Your Codec0535 object will be instantiated and called as such:
// Codec0535 codec = new Codec0535();
// codec.decode(codec.encode(url));