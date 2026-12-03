import util.*;

class SQL2408 {
    private final Map<String, Integer> cols = new HashMap<>();
    private final Map<String, Map<Integer, List<String>>> rows = new HashMap<>();
    private final Map<String, Integer> nxt = new HashMap<>();

    public SQL2408(String[] names, int[] columns) {
        for (int i = 0; i < names.length; ++i) {
            cols.put(names[i], columns[i]);
            rows.put(names[i], new HashMap<>());
            nxt.put(names[i], 1);
        }
    }

    public boolean ins(String name, String[] row) {
        if (!cols.containsKey(name) || row.length != cols.get(name)) {
            return false;
        }
        int id = nxt.get(name);
        rows.get(name).put(id, Arrays.asList(row));
        nxt.put(name, id + 1);
        return true;
    }

    public void rmv(String name, int rowId) {
        Map<Integer, List<String>> table = rows.get(name);
        if (table != null) {
            table.remove(rowId);
        }
    }

    public String sel(String name, int rowId, int columnId) {
        Map<Integer, List<String>> table = rows.get(name);
        if (table == null || !table.containsKey(rowId)) {
            return "<null>";
        }
        List<String> row = table.get(rowId);
        if (columnId < 1 || columnId > row.size()) {
            return "<null>";
        }
        return row.get(columnId - 1);
    }

    public String[] exp(String name) {
        Map<Integer, List<String>> table = rows.get(name);
        if (table == null) {
            return new String[0];
        }
        List<Integer> ids = new ArrayList<>(table.keySet());
        Collections.sort(ids);
        String[] ans = new String[ids.size()];
        for (int i = 0; i < ids.size(); ++i) {
            int id = ids.get(i);
            ans[i] = id + "," + String.join(",", table.get(id));
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"SQL\",\"ins\",\"sel\",\"ins\",\"exp\",\"rmv\",\"sel\",\"exp\"] [[[\"one\",\"two\",\"three\"],[2,3,1]],[\"two\",[\"first\",\"second\",\"third\"]],[\"two\",1,3],[\"two\",[\"fourth\",\"fifth\",\"sixth\"]],[\"two\"],[\"two\",1],[\"two\",2,2],[\"two\"]]");
        try {
            SQL2408 _o = new SQL2408(new String[]{"one", "two", "three"}, new int[]{2, 3, 1});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.ins("two", new String[]{"first", "second", "third"})));
            _r.add(LeetCodeUtils.show(_o.sel("two", 1, 3)));
            _r.add(LeetCodeUtils.show(_o.ins("two", new String[]{"fourth", "fifth", "sixth"})));
            _r.add(LeetCodeUtils.show(_o.exp("two")));
            _o.rmv("two", 1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.sel("two", 2, 2)));
            _r.add(LeetCodeUtils.show(_o.exp("two")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,true,\"third\",true,[\"1,first,second,third\",\"2,fourth,fifth,sixth\"],null,\"fifth\",[\"2,fourth,fifth,sixth\"]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"SQL\",\"ins\",\"sel\",\"rmv\",\"sel\",\"ins\",\"ins\"] [[[\"one\",\"two\",\"three\"],[2,3,1]],[\"two\",[\"first\",\"second\",\"third\"]],[\"two\",1,3],[\"two\",1],[\"two\",1,2],[\"two\",[\"fourth\",\"fifth\"]],[\"two\",[\"fourth\",\"fifth\",\"sixth\"]]]");
        try {
            SQL2408 _o = new SQL2408(new String[]{"one", "two", "three"}, new int[]{2, 3, 1});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.ins("two", new String[]{"first", "second", "third"})));
            _r.add(LeetCodeUtils.show(_o.sel("two", 1, 3)));
            _o.rmv("two", 1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.sel("two", 1, 2)));
            _r.add(LeetCodeUtils.show(_o.ins("two", new String[]{"fourth", "fifth"})));
            _r.add(LeetCodeUtils.show(_o.ins("two", new String[]{"fourth", "fifth", "sixth"})));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,true,\"third\",null,\"<null>\",false,true]");
        System.out.println();
    }
}

/**
 * Your SQL2408 object will be instantiated and called as such:
 * SQL2408 obj = new SQL2408(names, columns);
 * boolean param_1 = obj.ins(name,row);
 * obj.rmv(name,rowId);
 * String param_3 = obj.sel(name,rowId,columnId);
 * String[] param_4 = obj.exp(name);
 */
