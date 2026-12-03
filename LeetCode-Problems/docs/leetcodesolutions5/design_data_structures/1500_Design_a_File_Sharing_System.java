import util.*;

class FileSharing1500 {
    private int chunks;
    private int cur;
    private TreeSet<Integer> reused;
    private TreeMap<Integer, Set<Integer>> userChunks;

    public FileSharing1500(int m) {
        cur = 0;
        chunks = m;
        reused = new TreeSet<>();
        userChunks = new TreeMap<>();
    }

    public int join(List<Integer> ownedChunks) {
        int userID;
        if (reused.isEmpty()) {
            ++cur;
            userID = cur;
        } else {
            userID = reused.pollFirst();
        }
        userChunks.put(userID, new HashSet<>(ownedChunks));
        return userID;
    }

    public void leave(int userID) {
        reused.add(userID);
        userChunks.remove(userID);
    }

    public List<Integer> request(int userID, int chunkID) {
        if (chunkID < 1 || chunkID > chunks) {
            return Collections.emptyList();
        }
        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Set<Integer>> entry : userChunks.entrySet()) {
            if (entry.getValue().contains(chunkID)) {
                res.add(entry.getKey());
            }
        }
        if (!res.isEmpty()) {
            userChunks.computeIfAbsent(userID, k -> new HashSet<>()).add(chunkID);
        }
        return res;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"FileSharing\",\"join\",\"join\",\"join\",\"request\",\"request\",\"leave\",\"request\",\"leave\",\"join\"] [[4],[[1,2]],[[2,3]],[[4]],[1,3],[2,2],[1],[2,1],[2],[[]]]");
        try {
            FileSharing1500 _o = new FileSharing1500(4);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.join(LeetCodeUtils.list(1, 2))));
            _r.add(LeetCodeUtils.show(_o.join(LeetCodeUtils.list(2, 3))));
            _r.add(LeetCodeUtils.show(_o.join(LeetCodeUtils.list(4))));
            _r.add(LeetCodeUtils.show(_o.request(1, 3)));
            _r.add(LeetCodeUtils.show(_o.request(2, 2)));
            _o.leave(1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.request(2, 1)));
            _o.leave(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.join(LeetCodeUtils.list())));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,1,2,3,[2],[1,2],null,[],null,1]");
        System.out.println();
    }
}

/**
 * Your FileSharing1500 object will be instantiated and called as such:
 * FileSharing1500 obj = new FileSharing1500(m);
 * int param_1 = obj.join(ownedChunks);
 * obj.leave(userID);
 * List<Integer> param_3 = obj.request(userID,chunkID);
 */