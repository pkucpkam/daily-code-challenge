import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    private int[] parent;
    private int[] size;

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Ánh xạ mỗi email tới chỉ số tài khoản đầu tiên sở hữu nó; nếu gặp lại thì gộp 2 tài khoản
        Map<String, Integer> emailToAccount = new HashMap<>();
        for (int i = 0; i < n; i++) {
            List<String> acc = accounts.get(i);
            for (int j = 1; j < acc.size(); j++) {
                String email = acc.get(j);
                Integer prevAccount = emailToAccount.putIfAbsent(email, i);
                if (prevAccount != null) {
                    union(i, prevAccount);
                }
            }
        }

        // Gom các email duy nhất theo gốc đại diện (root) của thành phần liên thông
        Map<Integer, List<String>> merged = new HashMap<>();
        for (Map.Entry<String, Integer> entry : emailToAccount.entrySet()) {
            int root = find(entry.getValue());
            merged.computeIfAbsent(root, k -> new ArrayList<>()).add(entry.getKey());
        }

        // Sắp xếp danh sách email của mỗi tài khoản đã gộp và gắn tên chủ tài khoản vào đầu
        List<List<String>> result = new ArrayList<>(merged.size());
        for (Map.Entry<Integer, List<String>> entry : merged.entrySet()) {
            List<String> emails = entry.getValue();
            Collections.sort(emails);

            List<String> account = new ArrayList<>(emails.size() + 1);
            account.add(accounts.get(entry.getKey()).get(0));
            account.addAll(emails);
            result.add(account);
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Nén đường đi (Path Compression)
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return;
        }

        // Gộp theo kích thước (Union by Size)
        if (size[rootA] < size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        } else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }
}
