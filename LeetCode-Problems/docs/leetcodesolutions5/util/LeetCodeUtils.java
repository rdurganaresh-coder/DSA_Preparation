package util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

public final class LeetCodeUtils {
    private LeetCodeUtils() {}

    public static String show(Object o) {
        String s = Arrays.deepToString(new Object[]{o});
        return s.substring(1, s.length() - 1);
    }

    @SafeVarargs
    public static <T> List<T> list(T... a) {
        return new ArrayList<>(Arrays.asList(a));
    }

    public static TreeNode tree(Integer[] a) {
        if (a == null || a.length == 0 || a[0] == null) return null;
        TreeNode root = new TreeNode(a[0]);
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < a.length) {
            TreeNode n = q.poll();
            if (i < a.length && a[i] != null) {
                n.left = new TreeNode(a[i]);
                q.add(n.left);
            }
            i++;
            if (i < a.length && a[i] != null) {
                n.right = new TreeNode(a[i]);
                q.add(n.right);
            }
            i++;
        }
        return root;
    }

    public static String treeStr(TreeNode root) {
        List<String> out = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode n = q.poll();
            if (n == null) {
                out.add("null");
                continue;
            }
            out.add(String.valueOf(n.val));
            q.add(n.left);
            q.add(n.right);
        }
        while (!out.isEmpty() && out.get(out.size() - 1).equals("null")) {
            out.remove(out.size() - 1);
        }
        return "[" + String.join(",", out) + "]";
    }

    public static ListNode listNode(int[] a) {
        if (a == null) return null;
        ListNode dummy = new ListNode(0), cur = dummy;
        for (int v : a) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        return dummy.next;
    }

    public static String listStr(ListNode head) {
        List<String> out = new ArrayList<>();
        int guard = 0;
        for (ListNode p = head; p != null && guard++ < 100000; p = p.next) {
            out.add(String.valueOf(p.val));
        }
        return "[" + String.join(",", out) + "]";
    }

    public static GraphNode graph(int[][] adj) {
        if (adj == null || adj.length == 0) return null;
        GraphNode[] nodes = new GraphNode[adj.length + 1];
        for (int i = 1; i <= adj.length; i++) {
            nodes[i] = new GraphNode(i);
        }
        for (int i = 0; i < adj.length; i++) {
            for (int nb : adj[i]) {
                nodes[i + 1].neighbors.add(nodes[nb]);
            }
        }
        return nodes[1];
    }

    public static String graphStr(GraphNode node) {
        if (node == null) return "[]";
        Map<Integer, GraphNode> map = new TreeMap<>();
        Queue<GraphNode> q = new ArrayDeque<>();
        q.add(node);
        map.put(node.val, node);
        while (!q.isEmpty()) {
            GraphNode cur = q.poll();
            if (cur.neighbors != null) {
                for (GraphNode nb : cur.neighbors) {
                    if (!map.containsKey(nb.val)) {
                        map.put(nb.val, nb);
                        q.add(nb);
                    }
                }
            }
        }
        List<String> out = new ArrayList<>();
        for (GraphNode n : map.values()) {
            List<String> nbs = new ArrayList<>();
            if (n.neighbors != null) {
                for (GraphNode nb : n.neighbors) {
                    nbs.add(String.valueOf(nb.val));
                }
            }
            out.add("[" + String.join(",", nbs) + "]");
        }
        return "[" + String.join(",", out) + "]";
    }

    public static Node nary(Integer[] a) {
        if (a == null || a.length == 0 || a[0] == null) return null;
        Node root = new Node(a[0], new ArrayList<>());
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        int i = 2;
        while (!q.isEmpty() && i < a.length) {
            Node cur = q.poll();
            while (i < a.length && a[i] != null) {
                Node ch = new Node(a[i], new ArrayList<>());
                cur.children.add(ch);
                q.add(ch);
                i++;
            }
            i++;
        }
        return root;
    }

    public static String naryStr(Node root) {
        if (root == null) return "[]";
        List<String> out = new ArrayList<>();
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        out.add(String.valueOf(root.val));
        out.add("null");
        while (!q.isEmpty()) {
            Node cur = q.poll();
            if (cur.children != null) {
                for (Node ch : cur.children) {
                    out.add(String.valueOf(ch.val));
                    q.add(ch);
                }
            }
            out.add("null");
        }
        while (!out.isEmpty() && out.get(out.size() - 1).equals("null")) {
            out.remove(out.size() - 1);
        }
        return "[" + String.join(",", out) + "]";
    }
}
