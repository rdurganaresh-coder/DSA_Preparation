import util.*;

class BrowserHistory1472 {
    private Deque<String> stk1 = new ArrayDeque<>();
    private Deque<String> stk2 = new ArrayDeque<>();

    public BrowserHistory1472(String homepage) {
        visit(homepage);
    }

    public void visit(String url) {
        stk1.push(url);
        stk2.clear();
    }

    public String back(int steps) {
        for (; steps > 0 && stk1.size() > 1; --steps) {
            stk2.push(stk1.pop());
        }
        return stk1.peek();
    }

    public String forward(int steps) {
        for (; steps > 0 && !stk2.isEmpty(); --steps) {
            stk1.push(stk2.pop());
        }
        return stk1.peek();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"BrowserHistory\",\"visit\",\"visit\",\"visit\",\"back\",\"back\",\"forward\",\"visit\",\"forward\",\"back\",\"back\"] [[\"leetcode.com\"],[\"google.com\"],[\"facebook.com\"],[\"youtube.com\"],[1],[1],[1],[\"linkedin.com\"],[2],[2],[7]]");
        try {
            BrowserHistory1472 _o = new BrowserHistory1472("leetcode.com");
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.visit("google.com");
            _r.add("null");
            _o.visit("facebook.com");
            _r.add("null");
            _o.visit("youtube.com");
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.back(1)));
            _r.add(LeetCodeUtils.show(_o.back(1)));
            _r.add(LeetCodeUtils.show(_o.forward(1)));
            _o.visit("linkedin.com");
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.forward(2)));
            _r.add(LeetCodeUtils.show(_o.back(2)));
            _r.add(LeetCodeUtils.show(_o.back(7)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,null,null,null,\"facebook.com\",\"google.com\",\"facebook.com\",null,\"linkedin.com\",\"google.com\",\"leetcode.com\"]");
        System.out.println();
    }
}

/**
 * Your BrowserHistory1472 object will be instantiated and called as such:
 * BrowserHistory1472 obj = new BrowserHistory1472(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */