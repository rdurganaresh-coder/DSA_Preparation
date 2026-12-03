import util.*;

class TextEditor2296 {
    private StringBuilder left = new StringBuilder();
    private StringBuilder right = new StringBuilder();

    public TextEditor2296() {
    }

    public void addText(String text) {
        left.append(text);
    }

    public int deleteText(int k) {
        k = Math.min(k, left.length());
        left.setLength(left.length() - k);
        return k;
    }

    public String cursorLeft(int k) {
        k = Math.min(k, left.length());
        for (int i = 0; i < k; ++i) {
            right.append(left.charAt(left.length() - 1));
            left.deleteCharAt(left.length() - 1);
        }
        return left.substring(Math.max(left.length() - 10, 0));
    }

    public String cursorRight(int k) {
        k = Math.min(k, right.length());
        for (int i = 0; i < k; ++i) {
            left.append(right.charAt(right.length() - 1));
            right.deleteCharAt(right.length() - 1);
        }
        return left.substring(Math.max(left.length() - 10, 0));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"TextEditor\", \"addText\", \"deleteText\", \"addText\", \"cursorRight\", \"cursorLeft\", \"deleteText\", \"cursorLeft\", \"cursorRight\"] [[], [\"leetcode\"], [4], [\"practice\"], [3], [8], [10], [2], [6]]");
        try {
            TextEditor2296 _o = new TextEditor2296();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.addText("leetcode");
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.deleteText(4)));
            _o.addText("practice");
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.cursorRight(3)));
            _r.add(LeetCodeUtils.show(_o.cursorLeft(8)));
            _r.add(LeetCodeUtils.show(_o.deleteText(10)));
            _r.add(LeetCodeUtils.show(_o.cursorLeft(2)));
            _r.add(LeetCodeUtils.show(_o.cursorRight(6)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, 4, null, \"etpractice\", \"leet\", 4, \"\", \"practi\"]");
        System.out.println();
    }
}

/**
 * Your TextEditor2296 object will be instantiated and called as such:
 * TextEditor2296 obj = new TextEditor2296();
 * obj.addText(text);
 * int param_2 = obj.deleteText(k);
 * String param_3 = obj.cursorLeft(k);
 * String param_4 = obj.cursorRight(k);
 */