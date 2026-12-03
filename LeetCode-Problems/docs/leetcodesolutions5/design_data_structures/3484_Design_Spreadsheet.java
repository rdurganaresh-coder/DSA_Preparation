import util.*;

class Spreadsheet3484 {
    private Map<String, Integer> d = new HashMap<>();

    public Spreadsheet3484(int rows) {
    }

    public void setCell(String cell, int value) {
        d.put(cell, value);
    }

    public void resetCell(String cell) {
        d.remove(cell);
    }

    public int getValue(String formula) {
        int ans = 0;
        for (String cell : formula.substring(1).split("\\+")) {
            ans += Character.isDigit(cell.charAt(0)) ? Integer.parseInt(cell)
                                                     : d.getOrDefault(cell, 0);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Spreadsheet\", \"getValue\", \"setCell\", \"getValue\", \"setCell\", \"getValue\", \"resetCell\", \"getValue\"] [[3], [\"=5+7\"], [\"A1\", 10], [\"=A1+6\"], [\"B2\", 15], [\"=A1+B2\"], [\"A1\"], [\"=A1+B2\"]]");
        try {
            Spreadsheet3484 _o = new Spreadsheet3484(3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue("=5+7")));
            _o.setCell("A1", 10);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue("=A1+6")));
            _o.setCell("B2", 15);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue("=A1+B2")));
            _o.resetCell("A1");
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue("=A1+B2")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 12, null, 16, null, 25, null, 15]");
        System.out.println();
    }
}

/**
 * Your Spreadsheet3484 object will be instantiated and called as such:
 * Spreadsheet3484 obj = new Spreadsheet3484(rows);
 * obj.setCell(cell,value);
 * obj.resetCell(cell);
 * int param_3 = obj.getValue(formula);
 */
