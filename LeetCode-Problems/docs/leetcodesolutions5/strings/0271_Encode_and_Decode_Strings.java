import util.*;

class Codec0271 {

    // Encodes a list of strings to a single string.
    public String encode(List<String> strs) {
        StringBuilder ans = new StringBuilder();
        for (String s : strs) {
            ans.append((char) s.length()).append(s);
        }
        return ans.toString();
    }

    // Decodes a single string to a list of strings.
    public List<String> decode(String s) {
        List<String> ans = new ArrayList<>();
        int i = 0, n = s.length();
        while (i < n) {
            int size = s.charAt(i++);
            ans.add(s.substring(i, i + size));
            i += size;
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: design problem with custom inputs) =====
    public static void main(String[] args) {
        System.out.println("Running Codec0271 (design problem with custom inputs)");
        try {
            Codec0271 _tcSol = new Codec0271();
            Object _res = _tcSol.encode(new java.util.ArrayList<>());
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}

// Your Codec0271 object will be instantiated and called as such:
// Codec0271 codec = new Codec0271();
// codec.decode(codec.encode(strs));