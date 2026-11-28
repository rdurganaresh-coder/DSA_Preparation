#!/usr/bin/env python3
r"""
Download Java solutions for every problem in categorized_problems.md, organize
them into exact category folders, place all shared utility classes and
display/serializer helpers in a `util/` folder, and generate a runnable
`main()` method in every solution class.

Source: the public GitHub repo doocs/leetcode
(solution/<range>/<id>.<Title>/Solution.java + README_EN.md with the examples).

Usage:
    python get_java_solutions.py "D:\path\categorized_problems.md" -o "D:\proj\src\main\java\com\leetcode"
    python get_java_solutions.py list.md -o out --only 1 44 133 283
    python get_java_solutions.py list.md -o out --flat
    python get_java_solutions.py list.md -o out --overwrite
    python get_java_solutions.py list.md -o out --tests-only
"""
import argparse
import html
import json
import os
import re
import shutil
import sys
import time
import urllib.error
import urllib.parse
import urllib.request
from concurrent.futures import ThreadPoolExecutor

REPO = "doocs/leetcode"
BRANCH = "main"
API = f"https://api.github.com/repos/{REPO}"
RAW = f"https://raw.githubusercontent.com/{REPO}/{BRANCH}"
MAX_APPROACHES = 12
MARK = "// ===== Generated test cases"

STANDARD_CATEGORIES = {
    "arrays_hashing_greedy": "arrays_hashing_greedy",
    "backtracking": "backtracking",
    "binary_search": "binary_search",
    "bit_manipulation_math": "bit_manipulation_math",
    "design_data_structures": "design_data_structures",
    "dynamic_programming": "dynamic_programming",
    "graphs_shortest_path": "graphs_shortest_path",
    "heaps_priority_queues": "heaps_priority_queues",
    "linked_lists": "linked_lists",
    "matrices_grids": "matrices_grids",
    "sliding_window_two_pointers": "sliding_window_two_pointers",
    "sql_database": "sql_database",
    "stacks_queues": "stacks_queues",
    "strings": "strings",
    "trees_tries": "trees_tries",
}


def log(*a):
    print(*a, file=sys.stderr, flush=True)


def normalize_category(raw_cat):
    """Map markdown category heading to exact folder slug."""
    s = re.sub(r"\(\d+\)\s*$", "", raw_cat).strip()
    s = re.sub(r"[^a-zA-Z0-9]+", "_", s.lower()).strip("_")
    if s in STANDARD_CATEGORIES:
        return STANDARD_CATEGORIES[s]
    if not s:
        return "uncategorized"
    if s[0].isdigit():
        s = "_" + s
    return s


# ----------------------------------------------------------------- parsing
def parse_problems(md_path):
    """Return list of (id, title, category_slug) from the markdown tables."""
    category = "uncategorized"
    problems, seen = [], set()
    h2 = re.compile(r"^##\s+(?!#)(.+?)\s*$")
    row = re.compile(r"^\|\s*(\d+)\s*\|\s*(.+?)\s*\|")
    link = re.compile(r"^\[([^\]]+)\]\([^)]+\)$")

    with open(md_path, encoding="utf-8") as f:
        for line in f:
            line = line.rstrip("\r\n")
            m = h2.match(line)
            if m:
                heading = m.group(1).strip()
                if "Table of Contents" not in heading:
                    category = normalize_category(heading)
                continue
            m = row.match(line)
            if m:
                pid = int(m.group(1))
                if pid in seen:
                    continue
                seen.add(pid)
                raw_title = m.group(2).strip()
                lm = link.match(raw_title)
                title = lm.group(1).strip() if lm else raw_title
                problems.append((pid, title, category))
    return problems


# ------------------------------------------------------------------ http
class RateLimited(Exception):
    pass


def _headers():
    h = {"User-Agent": "java-solution-fetcher", "Accept": "application/vnd.github+json"}
    tok = os.environ.get("GITHUB_TOKEN")
    if tok:
        h["Authorization"] = f"Bearer {tok}"
    return h


def _get(url, headers=None, retries=3):
    """Return bytes, or None on 404. Raises RateLimited on 403/429."""
    for attempt in range(retries):
        try:
            req = urllib.request.Request(url, headers=headers or {"User-Agent": "java-solution-fetcher"})
            with urllib.request.urlopen(req, timeout=30) as r:
                return r.read()
        except urllib.error.HTTPError as e:
            if e.code == 404:
                return None
            if e.code in (403, 429):
                raise RateLimited(url)
            if attempt == retries - 1:
                raise
        except Exception:
            if attempt == retries - 1:
                raise
        time.sleep(1.5 * (attempt + 1))


def api_json(path):
    data = _get(f"{API}{path}", _headers())
    if data is None:
        raise RuntimeError(f"Not found: {path}")
    return json.loads(data)


def raw_url(path):
    return f"{RAW}/{urllib.parse.quote(path)}"


# ----------------------------------------------------------- mode 1: API
def build_index():
    """Map problem id -> list of repo paths to .java files (uses GitHub API)."""
    top = api_json(f"/git/trees/{BRANCH}:solution")
    index = {}
    for ent in top["tree"]:
        if ent["type"] != "tree":
            continue
        sub = api_json(f"/git/trees/{ent['sha']}?recursive=1")
        for item in sub["tree"]:
            if item["type"] != "blob" or not item["path"].endswith(".java"):
                continue
            folder = item["path"].split("/")[0]
            m = re.match(r"(\d+)\.", folder)
            if m:
                index.setdefault(int(m.group(1)), []).append(
                    f"solution/{ent['path']}/{item['path']}")
        log(f"  indexed {ent['path']}")
    return index


# ------------------------------------------------------ fetching a problem
def guess_folder(pid, title):
    lo = pid // 100 * 100
    return f"solution/{lo:04d}-{lo + 99:04d}/{pid:04d}.{title}"


def fetch_solutions(pid, title, index):
    """-> (repo_folder, [(file_name, text)]) using the index or by probing raw URLs."""
    if index is not None:
        paths = sorted(index.get(pid, []))
        if not paths:
            return None, []
        out = []
        for p in paths:
            data = _get(raw_url(p))
            if data:
                out.append((os.path.basename(p), data.decode("utf-8", "replace")))
        return os.path.dirname(paths[0]), out
    folder = guess_folder(pid, title)
    out = []
    for n in range(1, MAX_APPROACHES + 1):
        name = "Solution.java" if n == 1 else f"Solution{n}.java"
        data = _get(raw_url(f"{folder}/{name}"))
        if data is None:
            break
        out.append((name, data.decode("utf-8", "replace")))
    return folder, out


# ================================================================ utility files
UTIL_FILES = {
    "TreeNode.java": """public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode() {}

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
""",
    "ListNode.java": """public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {}

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
""",
    "Interval.java": """public class Interval {
    public int start;
    public int end;

    public Interval() {
        this.start = 0;
        this.end = 0;
    }

    public Interval(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public String toString() {
        return "[" + start + "," + end + "]";
    }
}
""",
    "GraphNode.java": """import java.util.ArrayList;
import java.util.List;

public class GraphNode {
    public int val;
    public List<GraphNode> neighbors;

    public GraphNode() {
        val = 0;
        neighbors = new ArrayList<>();
    }

    public GraphNode(int val) {
        this.val = val;
        neighbors = new ArrayList<>();
    }

    public GraphNode(int val, ArrayList<GraphNode> neighbors) {
        this.val = val;
        this.neighbors = neighbors;
    }
}
""",
    "Node.java": """import java.util.List;

public class Node {
    public int val;
    public List<Node> children;
    public Node left;
    public Node right;
    public Node next;
    public Node random;

    public Node() {}

    public Node(int val) {
        this.val = val;
    }

    public Node(int val, List<Node> children) {
        this.val = val;
        this.children = children;
    }
}
""",
    "NestedInteger.java": """import java.util.List;

public interface NestedInteger {
    boolean isInteger();
    Integer getInteger();
    void setInteger(int value);
    void add(NestedInteger ni);
    List<NestedInteger> getList();
}
""",
    "LeetCodeUtils.java": """import java.util.ArrayDeque;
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
""",
}


def write_util_package(out_dir, base_pkg):
    """Create the shared util/ directory with LeetCodeUtils and data structures."""
    util_dir = os.path.join(out_dir, "util")
    os.makedirs(util_dir, exist_ok=True)
    util_pkg = f"{base_pkg}.util" if base_pkg else "util"
    for fname, content in UTIL_FILES.items():
        full = f"package {util_pkg};\n\n{content}"
        with open(os.path.join(util_dir, fname), "w", encoding="utf-8", newline="\n") as f:
            f.write(full)
    return util_pkg


# ================================================================ test cases
EXAMPLE = re.compile(
    r"Input:\s*(.*?)\s*Output:\s*(.*?)\s*(?=Explanation:|Example\s*\d|Constraints:|Input:|\n\s*\n|\Z)", re.S)

DESIGN_EXAMPLE = re.compile(
    r"Input:?\s*(\[\s*\".*?\]\s*\[\s*\[.*?\]\s*\])\s*Output:?\s*(\[.*?\])\s*"
    r"(?=Explanation|Example\s*\d|Constraints|Input|\n\s*\n|\Z)", re.S)


def extract_examples(readme):
    """-> list of (input_text, output_text) from the problem description."""
    desc = readme.split("## Solutions")[0]
    desc = re.sub(r"<[^>]+>", "", desc)
    desc = html.unescape(desc).replace("\r", "").replace("**", "")
    out = []
    for i, o in EXAMPLE.findall(desc) + DESIGN_EXAMPLE.findall(desc):
        ex = (" ".join(i.split()), " ".join(o.split()))
        if ex not in out:
            out.append(ex)
    return out


def split_assignments(s):
    """'nums = [2,7,11,15], target = 9' -> ['[2,7,11,15]', '9'] (values in order)."""
    hits = []
    for m in re.finditer(r"(?:(?<=^)|(?<=[\s,]))([A-Za-z_]\w*)\s*=\s*", s):
        if s[:m.start()].count('"') % 2 == 0:
            hits.append(m)
    vals = []
    for i, m in enumerate(hits):
        end = hits[i + 1].start() if i + 1 < len(hits) else len(s)
        vals.append(s[m.end():end].strip().rstrip(",").strip())
    return vals


SHARED_TYPES = {
    "TreeNode": "tree",
    "ListNode": "list",
    "Interval": "interval",
    "GraphNode": "graph_node",
    "Node": "nary_node",
}


def lit(v, t):
    """Python (JSON) value -> Java literal of type t using LeetCodeUtils. Raises ValueError if unsupported."""
    t = t.replace(" ", "")
    if t in SHARED_TYPES:
        kind = SHARED_TYPES[t]
        if v is None:
            return "null"
        if not isinstance(v, list):
            raise ValueError("list expected")
        if kind == "tree":
            if not all(x is None or (isinstance(x, int) and not isinstance(x, bool)) for x in v):
                raise ValueError("tree values")
            return "LeetCodeUtils.tree(new Integer[]{" + ", ".join("null" if x is None else str(x) for x in v) + "})"
        if kind == "list":
            if not all(isinstance(x, int) and not isinstance(x, bool) for x in v):
                raise ValueError("list values")
            return "LeetCodeUtils.listNode(new int[]{" + ", ".join(str(x) for x in v) + "})"
        if kind == "interval":
            if len(v) != 2 or not all(isinstance(x, int) and not isinstance(x, bool) for x in v):
                raise ValueError("interval values")
            return f"new Interval({v[0]}, {v[1]})"
        if kind == "graph_node":
            if not all(isinstance(row, list) and all(isinstance(x, int) for x in row) for row in v):
                raise ValueError("graph adj list expected")
            rows = ", ".join("new int[]{" + ", ".join(str(x) for x in row) + "}" for row in v)
            return f"LeetCodeUtils.graph(new int[][]{{{rows}}})"
        if kind == "nary_node":
            if not all(x is None or (isinstance(x, int) and not isinstance(x, bool)) for x in v):
                raise ValueError("nary values")
            return "LeetCodeUtils.nary(new Integer[]{" + ", ".join("null" if x is None else str(x) for x in v) + "})"
    if t.endswith("[]"):
        if v is None:
            return "null"
        if not isinstance(v, list):
            raise ValueError("array expected")
        return f"new {t}{{" + ", ".join(lit(x, t[:-2]) for x in v) + "}"
    m = re.fullmatch(r"(?:java\.util\.)?List<(.+)>", t)
    if m:
        if v is None:
            return "null"
        if not isinstance(v, list):
            raise ValueError("list expected")
        return "LeetCodeUtils.list(" + ", ".join(lit(x, m.group(1)) for x in v) + ")"
    if v is None and t[:1].isupper():
        return "null"
    if t in ("int", "Integer"):
        if isinstance(v, int) and not isinstance(v, bool) and -2**31 <= v < 2**31:
            return str(v)
    elif t in ("long", "Long"):
        if isinstance(v, int) and not isinstance(v, bool):
            return f"{v}L"
    elif t in ("double", "Double"):
        if isinstance(v, (int, float)) and not isinstance(v, bool):
            return repr(float(v))
    elif t == "float":
        if isinstance(v, (int, float)) and not isinstance(v, bool):
            return repr(float(v)) + "f"
    elif t in ("boolean", "Boolean"):
        if isinstance(v, bool):
            return "true" if v else "false"
    elif t in ("char", "Character"):
        if isinstance(v, str) and len(v) == 1:
            c = {"'": "\\'", "\\": "\\\\", "\n": "\\n"}.get(v, v)
            return f"'{c}'"
    elif t == "String":
        if isinstance(v, str):
            return json.dumps(v, ensure_ascii=True)
    raise ValueError(f"unsupported {t}")


def class_span(text, name="Solution"):
    """(start, index of closing brace) of top-level class `name`, or None."""
    m = re.search(rf"\bclass\s+{re.escape(name)}\b[^{{;]*\{{", text)
    if not m:
        return None
    i, depth, n = m.end() - 1, 0, len(text)
    while i < n:
        c = text[i]
        if text.startswith("//", i):
            i = text.find("\n", i)
            if i < 0:
                return None
            continue
        if text.startswith("/*", i):
            i = text.find("*/", i + 2)
            if i < 0:
                return None
            i += 2
            continue
        if c in "\"'":
            q = c
            i += 1
            while i < n and text[i] != q:
                i += 2 if text[i] == "\\" else 1
        elif c == "{":
            depth += 1
        elif c == "}":
            depth -= 1
            if depth == 0:
                return m.start(), i
        i += 1
    return None


def split_params(s):
    out, depth, cur = [], 0, ""
    for ch in s:
        if ch == "<":
            depth += 1
        elif ch == ">":
            depth -= 1
        if ch == "," and depth == 0:
            out.append(cur)
            cur = ""
        else:
            cur += ch
    if cur.strip():
        out.append(cur)
    res = []
    for p in out:
        p = re.sub(r"\bfinal\b", "", p).strip()
        t, _, name = p.rpartition(" ")
        res.append((t.strip(), name.strip()))
    return res


SIG = re.compile(
    r"(?m)(?:^|(?<=[{};]))\s*public\s+((?:static\s+|final\s+)*)([\w.<>\[\],? ]+?)\s+(\w+)\s*\(([^)]*)\)"
    r"\s*(?:throws\s+[\w., ]+)?\{")


def find_method(body):
    for m in SIG.finditer(body):
        if "static" in m.group(1) or m.group(3) == "main":
            continue
        return m.group(2).strip(), m.group(3), split_params(m.group(4))
    return None


def jstr(s):
    return json.dumps(s, ensure_ascii=True)


def normalize_utility_refs(text):
    """Map Graph Node references to GraphNode so it coexists cleanly with N-ary Node in util/."""
    b = blank(text)
    if re.search(r"\bNode\b", b) and re.search(r"\.neighbors\b", b):
        text = re.sub(r"\bNode\b", "GraphNode", text)
    return text


def show_expr(ret, expr):
    """Java expression delegating formatting to LeetCodeUtils."""
    r = ret.replace(" ", "")
    fn = {
        "TreeNode": "LeetCodeUtils.treeStr",
        "ListNode": "LeetCodeUtils.listStr",
        "GraphNode": "LeetCodeUtils.graphStr",
        "Node": "LeetCodeUtils.naryStr",
    }
    if r in fn:
        return f"LeetCodeUtils.show({fn[r]}({expr}))"
    m = re.fullmatch(r"(?:java\.util\.)?List<(.+)>", r)
    if m and m.group(1) in fn:
        f = fn[m.group(1)]
        return (f"LeetCodeUtils.show(({expr}).stream().map(x -> {f}(x))"
                f".collect(java.util.stream.Collectors.toList()))")
    return f"LeetCodeUtils.show({expr})"


def format_test(k, inp, body, outp):
    body = "\n".join("            " + ln for ln in body.split("\n"))
    return (f'        System.out.println("Test {k}");\n'
            f'        System.out.println("  Input   : " + {jstr(inp)});\n'
            f"        try {{\n{body}\n"
            f"        }} catch (Throwable e) {{\n"
            f'            System.out.println("  Output  : ERROR " + e);\n'
            f"        }}\n"
            f'        System.out.println("  Expected: " + {jstr(outp)});\n'
            f"        System.out.println();\n")


def assemble_block(tests, setup):
    """Only generates main() — zero duplicate display/iterator/serializer methods."""
    main = ("\n    public static void main(String[] args) {\n"
            + (f"        {setup}\n" if setup else "")
            + "\n".join(tests) + "    }\n")
    return f"\n    {MARK} (from the problem examples) =====" + main


def build_tests(sig, examples, cls):
    """-> (java_block, number_of_tests) or None."""
    ret, name, params = sig
    tests = []
    for inp, outp in examples:
        try:
            vals = [json.loads(v) for v in split_assignments(inp)]
            if len(vals) != len(params):
                raise ValueError("arg count")
            decl = [f"{t} {n} = {lit(v, t)};" for (t, n), v in zip(params, vals)]
            call = f"_tcSol.{name}({', '.join(n for _, n in params)})"
            if ret == "void":
                p0t = params[0][0].replace(" ", "") if params else ""
                if not params or not (p0t.endswith("[]") or p0t in SHARED_TYPES):
                    raise ValueError("void without array")
                json.loads(outp)
                body = ("\n".join(decl) + f"\n{call};\n"
                        f'System.out.println("  Output  : " + {show_expr(params[0][0], params[0][1])});')
            else:
                lit(json.loads(outp), ret)
                body = ("\n".join(decl)
                        + f'\nSystem.out.println("  Output  : " + {show_expr(ret, call)});')
        except (ValueError, json.JSONDecodeError):
            continue
        tests.append(format_test(len(tests) + 1, inp, body, outp))
    if not tests:
        return None
    return assemble_block(tests, f"{cls} _tcSol = new {cls}();"), len(tests)


# ---- design-style problems (LRUCache, MinStack, ...) ------------------------
def find_class_by_base(text, base):
    """MinStack -> MinStack or MinStack0155 (top-level class in the file)."""
    for n in top_level_types(text):
        if re.fullmatch(re.escape(base) + r"(?:\d{4}(?:_\w+)?)?", n):
            return n
    return None


def class_members(text, cname):
    """-> (constructor params, {method: (return type, params)}) or None."""
    span = class_span(text, cname)
    if not span:
        return None
    body = text[span[0]:span[1]]
    m = re.search(rf"public\s+{re.escape(cname)}\s*\(([^)]*)\)\s*(?:throws\s+[\w., ]+)?\{{", body)
    ctor = split_params(m.group(1)) if m else []
    methods = {}
    for m in SIG.finditer(body):
        if "static" in m.group(1) or m.group(3) == "main":
            continue
        methods.setdefault(m.group(3), (m.group(2).strip(), split_params(m.group(4))))
    return ctor, methods


def build_design_tests(text, examples):
    """Examples shaped like  ["MinStack","push","top"] [[],[-2],[]]  ->
    (block, class that receives main) or None."""
    dec = json.JSONDecoder()
    tests, target = [], None
    for inp, outp in examples:
        try:
            s = inp.strip()
            ops, i = dec.raw_decode(s)
            args, _ = dec.raw_decode(s[i:].lstrip())
            if not (isinstance(ops, list) and isinstance(args, list) and ops
                    and len(ops) == len(args) and all(isinstance(o, str) for o in ops)):
                raise ValueError("not a design example")
            cname = find_class_by_base(text, ops[0])
            if cname is None or (target and cname != target):
                raise ValueError("class not found")
            members = class_members(text, cname)
            if members is None:
                raise ValueError("no class body")
            ctor, methods = members

            def lits(params, vals):
                if len(params) != len(vals):
                    raise ValueError("arg count")
                return ", ".join(lit(v, t) for (t, _), v in zip(params, vals))

            lines = [f"{cname} _o = new {cname}({lits(ctor, args[0])});",
                     "java.util.List<String> _r = new java.util.ArrayList<>();",
                     '_r.add("null");']
            for op, a in zip(ops[1:], args[1:]):
                if op not in methods:
                    raise ValueError("unknown method")
                ret, params = methods[op]
                call = f"_o.{op}({lits(params, a)})"
                if ret == "void":
                    lines += [call + ";", '_r.add("null");']
                else:
                    lines.append(f"_r.add({show_expr(ret, call)});")
            lines.append('System.out.println("  Output  : " + _r);')
        except (ValueError, json.JSONDecodeError, TypeError):
            continue
        target = cname
        tests.append(format_test(len(tests) + 1, inp, "\n".join(lines), outp))
    if not tests:
        return None
    return assemble_block(tests, ""), target


# ---- Fallback runnable main() so EVERY class compiles & prints a result -----
def _default_java_val(t):
    t = t.replace(" ", "")
    if t in ("int", "Integer", "short", "byte"):
        return "0"
    if t in ("long", "Long"):
        return "0L"
    if t in ("double", "Double"):
        return "0.0"
    if t in ("float", "Float"):
        return "0.0f"
    if t in ("boolean", "Boolean"):
        return "false"
    if t in ("char", "Character"):
        return "'a'"
    if t == "String":
        return '""'
    if t.endswith("[]"):
        base = t[:-2]
        dims = 1
        while base.endswith("[]"):
            base = base[:-2]
            dims += 1
        return f"new {base}" + "[0]" * dims
    if re.fullmatch(r"(?:java\.util\.)?List<.+>", t):
        return "new java.util.ArrayList<>()"
    if re.fullmatch(r"(?:java\.util\.)?Map<.+>", t):
        return "new java.util.HashMap<>()"
    if re.fullmatch(r"(?:java\.util\.)?Set<.+>", t):
        return "new java.util.HashSet<>()"
    return "null"


def inject_fallback_main(java_text, cls, reason):
    """Ensure every class has a runnable main() using LeetCodeUtils.show()."""
    if re.search(r"static\s+void\s+main\s*\(", java_text):
        return java_text
    if not cls or not class_span(java_text, cls):
        candidates = [t for t in top_level_types(java_text) if t not in SHARED_TYPES]
        cls = candidates[0] if candidates else None
    if not cls:
        return java_text
    span = class_span(java_text, cls)
    if not span:
        return java_text
    start, end = span
    header = java_text[start:java_text.find("{", start)]
    if re.search(r"\babstract\b", header):
        body = f'        System.out.println("{cls}: abstract class ({reason})");\n'
        block = f"\n    {MARK} (fallback runner: {reason}) =====\n    public static void main(String[] args) {{\n{body}    }}\n"
        return java_text[:end] + block + java_text[end:]

    body_text = java_text[start:end]
    sig = find_method(body_text)
    has_noarg_ctor = (
        not re.search(rf"\b{re.escape(cls)}\s*\(", body_text)
        or re.search(rf"\b{re.escape(cls)}\s*\(\s*\)", body_text)
    )

    lines = [f'        System.out.println("Running {cls} ({reason})");']
    if sig and has_noarg_ctor:
        ret, mname, params = sig
        args_str = ", ".join(_default_java_val(pt) for pt, _ in params)
        lines.append("        try {")
        lines.append(f"            {cls} _tcSol = new {cls}();")
        if ret == "void":
            lines.append(f"            _tcSol.{mname}({args_str});")
            lines.append('            System.out.println("  Output  : (void completed)");')
        else:
            lines.append(f"            Object _res = _tcSol.{mname}({args_str});")
            lines.append('            System.out.println("  Output  : " + LeetCodeUtils.show(_res));')
        lines.append("        } catch (Throwable e) {")
        lines.append('            System.out.println("  Output  : ERROR " + e);')
        lines.append("        }")
    else:
        lines.append('        System.out.println("  Status  : Ready (custom constructor/method required)");')

    block = (
        f"\n    {MARK} (fallback runner: {reason}) =====\n    public static void main(String[] args) {{\n"
        + "\n".join(lines)
        + "\n    }\n"
    )
    return java_text[:end] + block + java_text[end:]


def add_tests(java_text, examples, cls="Solution"):
    """-> (new_text, None) on full test success, or (new_text_with_fallback_main, reason)."""
    if MARK in java_text:
        return None, "already has tests"
    if re.search(r"static\s+void\s+main\s*\(", java_text):
        return None, "already has main"
    span = class_span(java_text, cls) if cls else None
    if span:
        start, end = span
        sig = find_method(java_text[start:end])
        if not sig:
            reason = "no public instance method"
            return inject_fallback_main(java_text, cls, reason), reason
        if not examples:
            reason = "no examples found"
            return inject_fallback_main(java_text, cls, reason), reason
        built = build_tests(sig, examples, cls)
        if not built:
            reason = f"unsupported types ({sig[0]} {sig[1]}(...))"
            return inject_fallback_main(java_text, cls, reason), reason
        return java_text[:end] + built[0] + java_text[end:], None
    if not examples:
        reason = "no examples found"
        return inject_fallback_main(java_text, cls, reason), reason
    design = build_design_tests(java_text, examples)
    if design:
        block, target = design
        end = class_span(java_text, target)[1]
        return java_text[:end] + block + java_text[end:], None
    reason = "design problem with custom inputs"
    return inject_fallback_main(java_text, cls, reason), reason


# ------------------------------------------------- naming / package / classes
def blank(text):
    """Replace comments, strings and char literals by spaces (keeps offsets and newlines)."""
    out, i, n = list(text), 0, len(text)

    def wipe(a, b):
        for k in range(a, b):
            if out[k] != "\n":
                out[k] = " "

    while i < n:
        if text.startswith("//", i):
            j = text.find("\n", i)
            j = n if j < 0 else j
            wipe(i, j)
            i = j
        elif text.startswith("/*", i):
            j = text.find("*/", i + 2)
            j = n if j < 0 else j + 2
            wipe(i, j)
            i = j
        elif text[i] in "\"'":
            q, j = text[i], i + 1
            while j < n and text[j] != q:
                j += 2 if text[j] == "\\" else 1
            j = min(j + 1, n)
            wipe(i, j)
            i = j
        else:
            i += 1
    return "".join(out)


TYPE_DECL = re.compile(r"\b(?:class|interface|enum|record)\s+([A-Za-z_]\w*)")


def top_level_types(text):
    """Names of the top-level classes / interfaces / enums / records in a file."""
    b = blank(text)
    depth_at, d = [], 0
    for ch in b:
        depth_at.append(d)
        if ch == "{":
            d += 1
        elif ch == "}":
            d -= 1
    names = []
    for m in TYPE_DECL.finditer(b):
        if depth_at[m.start()] == 0 and not b[:m.start()].rstrip().endswith("."):
            names.append(m.group(1))
    return names


def rename_types(text, tag, solution_name=None):
    """Append `tag` to helper types defined inside the file so they don't clash.
    The class called Solution gets `solution_name` (Solution<id>_<ProblemName>).
    -> (new_text, {old_name: new_name})"""
    text = re.sub(r"(?m)^public\s+((?:abstract\s+|final\s+)*(?:class|interface|enum|record)\b)", r"\1", text)
    names = list(dict.fromkeys(top_level_types(text)))
    if not names:
        return text, {}
    mapping = {n: f"{n}{tag}" for n in names}
    if solution_name and "Solution" in mapping:
        mapping["Solution"] = solution_name
    pat = re.compile(r"\b(" + "|".join(map(re.escape, names)) + r")\b")
    return pat.sub(lambda m: mapping[m.group(1)], text), mapping


def upgrade_solution_class_name(text, pid, title, approach=""):
    """Upgrade an already-downloaded class named Solution or Solution2973 to Solution2973_<Problem_Name>."""
    target = class_name(pid, title, approach)
    types = top_level_types(text)
    if target in types:
        return text, target
    old_candidates = [
        f"Solution{pid:04d}" + (f"_{approach}" if approach else ""),
        f"Solution{pid}" + (f"_{approach}" if approach else ""),
        "Solution",
    ]
    old = next((c for c in old_candidates if c in types), None)
    if old is None:
        old = next((t for t in types if re.fullmatch(r"Solution\d*(?:_\w+)?", t)), None)
    if old and old != target:
        text = re.sub(rf"\b{re.escape(old)}\b", target, text)
        return text, target
    return text, old or target


def infer_package(out_dir):
    """com.leetcode for .../src/main/java/com/leetcode ; None if not inside src/main/java."""
    parts = os.path.abspath(out_dir).replace("\\", "/").split("/")
    for i in range(len(parts) - 2):
        if parts[i:i + 3] == ["src", "main", "java"]:
            return ".".join(parts[i + 3:])
    return None


def slug(title):
    return re.sub(r"[^A-Za-z0-9]+", "_", title).strip("_")


def class_name(pid, title, approach=""):
    """(35, 'Search Insert Position') -> 'Solution0035_Search_Insert_Position';
    approach '2' -> 'Solution0035_Search_Insert_Position_2'."""
    name = f"Solution{pid:04d}_{slug(title)}"
    return name + (f"_{approach}" if approach else "")


def approach_of(file_name):
    """'Solution.java' -> '' ; 'Solution2.java' -> '2'"""
    stem = file_name[:-len(".java")]
    m = re.fullmatch(r"Solution(\d*)", stem)
    return m.group(1) if m else re.sub(r"\W+", "_", stem)


def out_name(pid, title, approach=""):
    return f"{pid:04d}_{slug(title)}" + (f"_{approach}" if approach else "") + ".java"


def sync_header(text, pkg, util_pkg):
    """Replace or insert package declaration and `import <util_pkg>.*;` cleanly."""
    text = re.sub(r"(?m)^\s*package\s+[\w.]+\s*;\s*\n*", "", text, count=1)
    if util_pkg:
        text = re.sub(rf"(?m)^\s*import\s+{re.escape(util_pkg)}\.\*\s*;\s*\n*", "", text)
    lines = text.splitlines(True)
    idx = 0
    while idx < len(lines) and (not lines[idx].strip() or lines[idx].lstrip().startswith(("//", "/*", "*"))):
        idx += 1
    header = []
    if pkg:
        header.append(f"package {pkg};\n\n")
    if util_pkg and util_pkg != pkg:
        header.append(f"import {util_pkg}.*;\n")
    if header:
        if not header[-1].endswith("\n\n"):
            header.append("\n")
        return "".join(lines[:idx]) + "".join(header) + "".join(lines[idx:])
    return text


# -------------------------------------------------------------------- main
def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("markdown", help="path to categorized_problems.md")
    ap.add_argument("-o", "--out", default="java_solutions")
    ap.add_argument("--package", help="Java package line to add (default: taken from the "
                    "output path if it contains src/main/java/..., else none)")
    ap.add_argument("--flat", action="store_true", help="don't create category sub-folders")
    ap.add_argument("--no-package", action="store_true", help="don't add a package line")
    ap.add_argument("--no-tests", action="store_true", help="skip problem example parsing (still adds runnable main)")
    ap.add_argument("--overwrite", action="store_true",
                    help="replace files that already exist (this overwrites your own edits!)")
    ap.add_argument("--tests-only", action="store_true",
                    help="don't download solutions: organize into category folders, rename classes & add main()")
    ap.add_argument("--only", nargs="+", type=int, help="only these problem IDs (for testing)")
    ap.add_argument("--workers", type=int, default=8)
    args = ap.parse_args()

    problems = parse_problems(args.markdown)
    if args.only:
        problems = [p for p in problems if p[0] in set(args.only)]

    cat_counts = {}
    for _, _, c in problems:
        cat_counts[c] = cat_counts.get(c, 0) + 1
    print(f"Parsed {len(problems)} problems across {len(cat_counts)} categories from {args.markdown}", flush=True)
    for c in sorted(cat_counts):
        print(f"  - {c}: {cat_counts[c]}", flush=True)

    base_pkg = None if args.no_package else (args.package if args.package is not None
                                             else infer_package(args.out))
    util_pkg = write_util_package(args.out, base_pkg)
    print(f"Output folder: {os.path.abspath(args.out)}  |  base package: {base_pkg or '(none)'}"
          f"  |  util package: {util_pkg}  |  {'flat' if args.flat else 'one folder per category'}", flush=True)

    def base_for(cat):
        return args.out if args.flat else os.path.join(args.out, cat)

    def package_for(cat):
        if not base_pkg:
            return None
        return base_pkg if args.flat else f"{base_pkg}.{cat}"

    index = None
    if not args.tests_only:
        print("Indexing Java files in the solutions repo...", flush=True)
        try:
            index = build_index()
        except RateLimited:
            log("\nGitHub API rate limit hit -> switching to raw-download mode "
                "(slower, matches by problem title). Set GITHUB_TOKEN to avoid this.\n")

    def problem_folder(pid, title):
        if index is not None:
            paths = sorted(index.get(pid, []))
            return os.path.dirname(paths[0]) if paths else None
        return guess_folder(pid, title)

    def find_existing_files(pid, title, cat):
        """Find existing .java files for this problem in target dir, root out dir, or uncategorized."""
        prefix = out_name(pid, title)[:-len(".java")]
        search_dirs = [base_for(cat), args.out, os.path.join(args.out, "uncategorized")]
        found_map = {}
        for d in search_dirs:
            if not os.path.isdir(d):
                continue
            for f in os.listdir(d):
                if f.endswith(".java") and (f == prefix + ".java" or f.startswith(prefix + "_")):
                    if f not in found_map:
                        found_map[f] = os.path.join(d, f)
        return [(f, found_map[f]) for f in sorted(found_map)]

    def retest(p):
        """Organize into category folder, upgrade class name, and add test cases / main."""
        pid, title, cat = p
        existing = find_existing_files(pid, title, cat)
        if not existing:
            return p, "missing", [], None
        prefix = out_name(pid, title)[:-len(".java")]
        target_dir = base_for(cat)
        todo = []
        already_done = []
        for f, src_path in existing:
            with open(src_path, encoding="utf-8") as fh:
                t = fh.read()
            suffix = f[len(prefix):-len(".java")].lstrip("_")
            expected_cls = class_name(pid, title, suffix)
            needs_move = os.path.abspath(os.path.dirname(src_path)) != os.path.abspath(target_dir)
            if MARK in t and expected_cls in top_level_types(t) and not needs_move:
                already_done.append((f, None, "already has tests"))
            else:
                todo.append((f, src_path, t))
        if not todo:
            return p, "ok", already_done, None

        need_readme = any(MARK not in t for _, _, t in todo) and not args.no_tests
        readme = None
        if need_readme:
            folder = problem_folder(pid, title)
            readme = _get(raw_url(f"{folder}/README_EN.md")) if folder else None
        examples = extract_examples(readme.decode("utf-8", "replace")) if readme else []

        results = list(already_done)
        for f, src_path, t in todo:
            suffix = f[len(prefix):-len(".java")].lstrip("_")
            t = normalize_utility_refs(t)
            t, cls = upgrade_solution_class_name(t, pid, title, suffix)
            reason = None
            if MARK not in t:
                if args.no_tests:
                    reason = "--no-tests specified"
                    t = inject_fallback_main(t, cls, reason)
                elif readme is None:
                    reason = "problem page not found"
                    t = inject_fallback_main(t, cls, reason)
                else:
                    new, reason = add_tests(t, examples, cls)
                    if new is not None:
                        t = new
            t = sync_header(t, package_for(cat), util_pkg)
            dest_path = os.path.join(target_dir, f)
            if os.path.abspath(src_path) != os.path.abspath(dest_path) and os.path.exists(src_path):
                os.remove(src_path)
            results.append((f, t, reason))
        return p, "ok", results, None

    def work(p):
        pid, title, cat = p
        try:
            if args.tests_only:
                return retest(p)
            first = os.path.join(base_for(cat), out_name(pid, title))
            if os.path.exists(first) and not args.overwrite:
                return p, "exists", [], None
            folder, files = fetch_solutions(pid, title, index)
            if not files:
                return p, "missing", [], None
            examples, why = [], None
            if not args.no_tests:
                readme = _get(raw_url(f"{folder}/README_EN.md"))
                if readme is None:
                    why = "problem page not found"
                else:
                    examples = extract_examples(readme.decode("utf-8", "replace"))
            else:
                why = "--no-tests specified"
            results = []
            for name, text in files:
                ap_ = approach_of(name)
                tag = f"{pid:04d}" + (f"_{ap_}" if ap_ else "")
                sol_cls = class_name(pid, title, ap_)
                text, mapping = rename_types(text, tag, sol_cls)
                text = normalize_utility_refs(text)
                target_cls = mapping.get("Solution", sol_cls)
                reason = why
                if why:
                    text = inject_fallback_main(text, target_cls, why)
                else:
                    new, reason = add_tests(text, examples, target_cls)
                    if new is not None:
                        text = new
                text = sync_header(text, package_for(cat), util_pkg)
                results.append((out_name(pid, title, ap_), text, reason))
            return p, "ok", results, None
        except Exception as e:
            return p, "error", [], str(e)

    found = tested = fallback_cnt = 0
    missing, fallback_files, errors = [], [], []
    with ThreadPoolExecutor(max_workers=args.workers) as ex:
        for i, (p, status, results, err) in enumerate(ex.map(work, problems), 1):
            pid, title, cat = p
            if status == "missing":
                missing.append(p)
            elif status == "error":
                errors.append((p, err))
                log(f"  ! {pid} {title}: {err}")
            elif status == "ok":
                found += 1
                os.makedirs(base_for(cat), exist_ok=True)
                for fname, text, reason in results:
                    dest = os.path.join(base_for(cat), fname)
                    if text is not None:
                        if os.path.exists(dest) and not (args.overwrite or args.tests_only):
                            continue
                        with open(dest, "w", encoding="utf-8", newline="\n") as f:
                            f.write(text)
                    if reason is None:
                        tested += 1
                    elif reason != "already has tests":
                        fallback_cnt += 1
                        fallback_files.append((fname, reason))
            if i % 100 == 0:
                print(f"  {i}/{len(problems)} processed...", flush=True)

    uncat_dir = os.path.join(args.out, "uncategorized")
    if os.path.isdir(uncat_dir) and not os.listdir(uncat_dir):
        shutil.rmtree(uncat_dir)

    print(f"\nDone. {found} problems processed: {tested} files with example test cases, "
          f"{fallback_cnt} files with fallback main(); {len(missing)} problems have no Java solution"
          + (f"; {len(errors)} errors (re-run to retry)." if errors else "."))
    os.makedirs(args.out, exist_ok=True)
    if missing:
        with open(os.path.join(args.out, "_missing.txt"), "w", encoding="utf-8") as f:
            for pid, title, cat in missing:
                f.write(f"{pid}\t{title}\t{cat}\n")
        print(f"Problems without Java solutions: {os.path.join(args.out, '_missing.txt')}")
    if fallback_files:
        with open(os.path.join(args.out, "_no_tests.txt"), "w", encoding="utf-8") as f:
            for fname, reason in fallback_files:
                f.write(f"{reason}\t{fname}\n")
        print(f"Files with fallback main(): {os.path.join(args.out, '_no_tests.txt')}")


if __name__ == "__main__":
    main()
