class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word; // Khác null khi nút này là điểm kết thúc của một từ trong từ điển
    }

    private String best = "";

    public String longestWord(String[] words) {
        best = "";
        TrieNode root = new TrieNode();
        for (String w : words) {
            insert(root, w);
        }

        // Chỉ đi sâu vào các nhánh mà mọi tiền tố trung gian đều là từ hợp lệ
        for (TrieNode child : root.children) {
            if (child != null && child.word != null) {
                dfs(child);
            }
        }

        return best;
    }

    private void insert(TrieNode root, String w) {
        TrieNode curr = root;
        for (int i = 0; i < w.length(); i++) {
            int idx = w.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.word = w;
    }

    private void dfs(TrieNode node) {
        // Duyệt con theo thứ tự 'a'..'z' nên từ đầu tiên đạt độ dài mới luôn nhỏ nhất về từ điển
        if (node.word.length() > best.length()) {
            best = node.word;
        }

        for (TrieNode child : node.children) {
            if (child != null && child.word != null) {
                dfs(child);
            }
        }
    }
}
