# 📚 Giải thích Chi tiết Bài 721 - Accounts Merge

**Mục tiêu:** Cho danh sách `accounts`, mỗi phần tử gồm tên chủ tài khoản ở vị trí `0` và các địa chỉ email ở các vị trí tiếp theo. Hai tài khoản thuộc về cùng một người nếu có **ít nhất một email chung** (lưu ý: trùng tên chưa chắc cùng một người). Hãy gộp các tài khoản của cùng một người lại, loại bỏ email trùng và sắp xếp danh sách email tăng dần theo thứ tự từ điển.

---

## 🎯 Phân tích bài toán

### 1. Mô hình hóa bằng Thành phần liên thông & Disjoint Set Union (DSU)
- Xem mỗi tài khoản `accounts[i]` ($0 \le i < N$) là một **đỉnh** trong đồ thị.
- Nếu hai tài khoản `i` và `j` cùng chứa một email $e$, chúng thuộc cùng một người $\implies$ nối cạnh (gộp tập hợp) giữa `i` và `j`.
- Tính chất bắc cầu: nếu tài khoản $A$ chung email với $B$, và $B$ chung email với $C$, thì $A, B, C$ đều thuộc cùng một người!
- **Bí quyết triển khai gọn nhất:**
  1. Dùng `HashMap<String, Integer> emailToAccount` lưu chỉ số tài khoản đầu tiên chứa mỗi email.
  2. Khi duyệt tài khoản `i` và gặp email `e`:
     - Nếu `e` chưa từng thấy $\implies$ ghi `emailToAccount.put(e, i)`.
     - Nếu `e` đã xuất hiện ở tài khoản `prev` $\implies$ gọi `union(i, prev)`.
  3. Sau khi quét hết, duyệt qua `emailToAccount.entrySet()` (mỗi email duy nhất xuất hiện **đúng 1 lần** nên tự động khử trùng lặp!), tìm `root = find(accountIdx)` rồi gom email vào danh sách của `root`.
  4. Sắp xếp từng danh sách email, gắn tên `accounts.get(root).get(0)` lên đầu và đưa vào kết quả.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Dựng đồ thị Email + DFS/BFS | Cách 2: Union-Find (DSU) trên chỉ số tài khoản ⭐ |
| :--- | :--- | :--- |
| **Cơ chế** | Tạo danh sách kề giữa các email rồi DFS từng thành phần liên thông | DSU hợp nhất trực tiếp các chỉ số tài khoản `[0..n-1]` |
| **Độ phức tạp Thời gian** | $\mathcal{O}(NK \log(NK))$ ($N$: số tài khoản, $K$: số email/tài khoản) | **$\mathcal{O}(NK \cdot \alpha(N) + NK \log(NK))$** |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(NK)$ (đồ thị + tập `visited`) | $\mathcal{O}(NK)$ (chỉ mảng `parent`/`size` cỡ $N$ + map email) |
| **Đánh giá** | Tốn bộ nhớ dựng danh sách kề giữa mọi email | **Cực kỳ gọn, ít cấp phát đối tượng, chuẩn phỏng vấn DSU** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Quan hệ tương đương:** Quan hệ "thuộc cùng một người" là bao đóng bắc cầu của quan hệ "có chung ít nhất một email". Khi gặp email `e` ở tài khoản `i` và tài khoản đầu tiên chứa nó là `prev`, lệnh `union(i, prev)` hợp nhất hai lớp tương đương lại; mọi tài khoản sau này cũng chứa `e` đều sẽ nối vào `prev`, nên toàn bộ các tài khoản chia sẻ bất kỳ email nào đều nằm chung một cây DSU.
2. **Tên tài khoản nhất quán:** Đề bài đảm bảo tất cả tài khoản thuộc cùng một người luôn có cùng tên, nên `accounts.get(root).get(0)` luôn là tên đúng của toàn nhóm.
3. **Không trùng email & đúng thứ tự:** Do `emailToAccount` là một `HashMap` lấy email làm khóa, mỗi email phân biệt chỉ được phân bổ vào đúng 1 nhóm `merged[root]` một lần duy nhất, sau đó được sắp xếp bằng `Collections.sort(emails)`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Disjoint Set Union (Union-Find)

### 💡 Thuật toán chi tiết
1. Khởi tạo DSU kích thước $N = \text{accounts.size()}$ với `parent[i] = i`, `size[i] = 1`.
2. Tạo `Map<String, Integer> emailToAccount = new HashMap<>()`.
3. Duyệt `i` từ `0` đến `N - 1`, và mỗi email `email` trong `accounts.get(i)`:
   - Gọi `prevAccount = emailToAccount.putIfAbsent(email, i)`.
   - Nếu `prevAccount != null`: gọi `union(i, prevAccount)`.
4. Tạo `Map<Integer, List<String>> merged = new HashMap<>()`.
5. Duyệt từng `(email, accIdx)` trong `emailToAccount.entrySet()`:
   - Tìm `root = find(accIdx)` và thêm `email` vào `merged[root]`.
6. Với mỗi `(root, emails)` trong `merged.entrySet()`:
   - Sắp xếp `emails`.
   - Tạo danh sách gồm `accounts.get(root).get(0)` theo sau bởi `emails`, thêm vào `result`.
7. Trả về `result`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `accounts`:
- `0`: `["John", "johnsmith@mail.com", "john_newyork@mail.com"]`
- `1`: `["John", "johnsmith@mail.com", "john00@mail.com"]`
- `2`: `["Mary", "mary@mail.com"]`
- `3`: `["John", "johnnybravo@mail.com"]`

**Quá trình Union-Find:**
1. Duyệt `0`: `johnsmith@mail.com -> 0`, `john_newyork@mail.com -> 0`.
2. Duyệt `1`: gặp `johnsmith@mail.com` đã thuộc `0` $\implies$ `union(1, 0)` (gộp `0` và `1` về gốc `0`); thêm `john00@mail.com -> 1`.
3. Duyệt `2`: `mary@mail.com -> 2`.
4. Duyệt `3`: `johnnybravo@mail.com -> 3`.
5. Gom theo `find(accIdx)`:
   - Gốc `0` (tên `"John"`): `["john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"]` (sau sort).
   - Gốc `2` (tên `"Mary"`): `["mary@mail.com"]`.
   - Gốc `3` (tên `"John"`): `["johnnybravo@mail.com"]`.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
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
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`Integer prevAccount = emailToAccount.putIfAbsent(email, i);`**:
   - Thực hiện vừa tra cứu vừa chèn chỉ trong **1 lần băm**: trả về `null` nếu email mới xuất hiện lần đầu, hoặc trả về chỉ số tài khoản trước đó để gọi `union(i, prevAccount)`.
2. **`for (Map.Entry<String, Integer> entry : emailToAccount.entrySet())`**:
   - Duyệt trên tập khóa của `HashMap` giúp loại bỏ hoàn toàn email trùng lặp ngay trong bước gom nhóm mà không cần dùng `Set` phụ.
3. **`parent[x] = find(parent[x]);` & `Union by Size`**:
   - Kết hợp **Path Compression** và **Union by Size** giữ chi phí mỗi thao tác DSU ở mức $\mathcal{O}(\alpha(N)) \approx \mathcal{O}(1)$.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

Gọi $N$ là số tài khoản ($N \le 1000$), $K$ là số email tối đa trong một tài khoản ($K \le 10$), $L$ là độ dài tối đa của mỗi chuỗi ($L \le 30$), và $E \le N \cdot K$ là tổng số email.

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(E \cdot L \cdot \alpha(N) + E \cdot L \log E)$**:
  - Băm và DSU trên toàn bộ email mất $\mathcal{O}(E \cdot (L + \alpha(N)))$.
  - Sắp xếp các danh sách email ở cuối mất tổng cộng tối đa $\mathcal{O}(E \cdot L \log E)$.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(N + E \cdot L)$**:
  - Lưu mảng `parent`, `size` kích thước $N$, và các bản đồ `emailToAccount`, `merged` chứa tổng cộng tối đa $E$ email.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **DSU trên chỉ số tài khoản gọn hơn DSU trên chuỗi email:**
   - Thay vì dùng `Map<String, String> parent` cho mọi chuỗi email, đánh DSU trên mảng `int[n]` của chỉ số tài khoản vừa nhanh hơn vừa dễ tìm lại tên chủ tài khoản qua `accounts.get(root).get(0)`.
2. **Lưu ý trường hợp email trùng ngay trong cùng 1 tài khoản:**
   - Dù một tài khoản chứa email lặp lại (ví dụ `["A", "x@m.co", "x@m.co"]`), `union(i, i)` tự thoát và `emailToAccount` chỉ giữ 1 bản sao duy nhất của `"x@m.co"`.
