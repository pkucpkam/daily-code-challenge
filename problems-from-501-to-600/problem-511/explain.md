# 📚 Giải thích Chi tiết Bài 720 - Longest Word in Dictionary

**Mục tiêu:** Cho mảng từ điển `words` gồm các chuỗi chữ cái tiếng Anh thường. Hãy tìm **từ dài nhất** trong `words` sao cho có thể xây dựng từ đó từng ký tự một (từ trái sang phải) mà mọi tiền tố độ dài $1, 2, \dots, |w|-1$ đều tồn tại trong `words`. Nếu nhiều từ cùng dài nhất, chọn từ **nhỏ nhất theo thứ tự từ điển**. Nếu không có từ nào thỏa mãn, trả về `""`.

---

## 🎯 Phân tích bài toán

### 1. Điều kiện để một từ $w$ hợp lệ
Từ $w$ có độ dài $k$ xây dựng được từng ký tự một khi và chỉ khi **tất cả các tiền tố khác rỗng** của nó ($w[0..0], w[0..1], \dots, w[0..k-1]$) đều là các từ có mặt trong `words`.

### 2. Mô hình hóa bằng Cây tiền tố (Trie) + DFS
- Khi chèn toàn bộ `words` vào một **Trie** (trong đó mỗi nút lưu `word` nếu là kết thúc của một từ trong từ điển):
  - Một nút bất kỳ trên Trie đại diện cho một tiền tố $p$.
  - Điều kiện "mọi tiền tố của $w$ đều thuộc `words`" tương đương chính xác với việc **trên đường đi từ gốc tới nút của $w$, mọi nút đi qua (trừ gốc rỗng) đều có `node.word != null`**!
- Khi thực hiện **DFS** từ gốc và chỉ cho phép rẽ vào những nút con có `child.word != null`:
  1. Mọi nút đặt chân tới đều chắc chắn là một từ hợp lệ có thể xây dựng từ trái sang phải.
  2. Vì mảng `children` được duyệt từ chỉ số `0` (`'a'`) đến `25` (`'z'`), nên theo thứ tự duyệt tiền thứ tự (pre-order), các từ được thăm tăng dần theo **thứ tự từ điển**.
  3. Nhờ vậy, khi cập nhật `if (node.word.length() > best.length()) best = node.word;` (dùng `>` thay vì `>=`), từ đầu tiên chạm được một kỷ lục độ dài mới chắc chắn có **thứ tự từ điển nhỏ nhất** trong tất cả các từ cùng độ dài!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Trie + DFS theo thứ tự `'a'..'z'` ⭐ | Cách 2: Sắp xếp từ điển + `HashSet` |
| :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | **$\mathcal{O}(\sum |w_i|)$** (tuyến tính theo tổng độ dài ký tự) | $\mathcal{O}(N \log N \cdot L + \sum |w_i|)$ |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(\sum |w_i|)$ (các nút Trie) | $\mathcal{O}(\sum |w_i|)$ (`HashSet` + chuỗi `substring`) |
| **Đánh giá** | **Tối ưu tiệm cận, không cắt chuỗi trung gian, chuẩn mực Trie** | Code rất ngắn gọn (10 dòng), dễ cài đặt nhanh |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Tính đầy đủ & đúng đắn của tập từ hợp lệ:**
   - Giả sử nút $u$ được hàm `dfs(u)` ghé thăm qua đường đi $r \to u_1 \to u_2 \to \dots \to u_k = u$. Vì điều kiện gọi đệ quy luôn đòi hỏi `child.word != null`, mọi tiền tố độ dài $1, 2, \dots, k$ của `u.word` đều tồn tại trong `words`.
   - Ngược lại, mọi từ $w$ xây dựng được từng bước một từ trái sang phải đều có tất cả các nút tiền tố trên Trie mang `word != null`, nên chắc chắn được DFS thăm đúng một lần.
2. **Thứ tự từ điển tối ưu:**
   - Trong phép duyệt DFS luôn lặp `children[0..25]` (tức `'a'` trước `'z'`), mọi nút có chuỗi nhỏ hơn theo thứ tự từ điển đều được xét trước (hoặc đứng ở nhánh tổ tiên/nhánh trái hơn).
   - Vì chỉ cập nhật `best` khi `node.word.length() > best.length()`, nếu có hai từ hợp lệ cùng độ dài $L_{\max}$, từ nhỏ hơn về từ điển được thăm trước sẽ giữ kỷ lục `best`, còn từ đứng sau không thể ghi đè.
3. Nếu không có từ độ dài 1 nào trong `words`, `root.children` không có con nào thỏa `child.word != null` nên `best` giữ nguyên `""`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Trie + DFS

### 💡 Thuật toán chi tiết
1. Định nghĩa `TrieNode` gồm `TrieNode[26] children` và `String word`.
2. Chèn toàn bộ các từ trong `words` vào Trie bắt đầu từ `root`.
3. Duyệt `child` trong `root.children` (từ `'a'` đến `'z'`): nếu `child != null && child.word != null`, gọi `dfs(child)`.
4. Trong `dfs(node)`:
   - Nếu `node.word.length() > best.length()`, cập nhật `best = node.word`.
   - Duyệt `child` trong `node.children`: nếu `child != null && child.word != null`, đệ quy `dfs(child)`.
5. Trả về `best`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `words = ["a", "banana", "app", "appl", "ap", "apply", "apple"]`:

```text
          (root)
         /      \
      'a' ("a")  'b' (null -> BỊ CHẶN NGAY, không duyệt "banana"!)
       |
      'p' ("ap")
       |
      'p' ("app")
       |
      'l' ("appl")
      /          \
   'e' ("apple") 'y' ("apply")
```

**Quá trình DFS:**
1. Gặp `'a'` (`"a"`): `best = "a"`.
2. Xuống `"ap"` $\to$ `"app"` $\to$ `"appl"`: `best` lần lượt thành `"ap"`, `"app"`, `"appl"`.
3. Xét con `'e'` trước `'y'`: gặp `"apple"` (dài 5 > 4) $\implies$ `best = "apple"`.
4. Xét con `'y'`: gặp `"apply"` (dài 5 == 5, không lớn hơn) $\implies$ giữ nguyên **`"apple"`** ✅.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

### Cách 1: Trie + DFS $\mathcal{O}(\sum |w_i|)$ ⭐ (Khuyên dùng)

```java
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
```

---

### Cách 2 (Tham khảo): Sắp xếp từ điển + `HashSet`

```java
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class SolutionSort {
    public String longestWord(String[] words) {
        Arrays.sort(words);
        Set<String> built = new HashSet<>();
        String best = "";

        for (String word : words) {
            if (word.length() == 1 || built.contains(word.substring(0, word.length() - 1))) {
                built.add(word);
                if (word.length() > best.length()) {
                    best = word;
                }
            }
        }

        return best;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`String word;` trong `TrieNode`**:
   - Thay vì chỉ lưu cờ `boolean isEnd` rồi phải truyền kèm `StringBuilder` để ghép lại từ khi DFS, lưu thẳng tham chiếu chuỗi `w` tại nút lá giúp lấy kết quả tức thì và giữ code gọn sạch.
2. **`if (child != null && child.word != null)`**:
   - Đây chính là bộ lọc cắt tỉa cốt lõi: nhánh nào bị đứt quãng tiền tố (`child.word == null`, như `'b'` của `"banana"`) sẽ bị chặn ngay lập tức.
3. **`if (node.word.length() > best.length()) best = node.word;`**:
   - So sánh lớn hơn hẳn (`>`) kết hợp với thứ tự duyệt `0..25` tự động giải quyết điều kiện phụ "nhỏ nhất theo thứ tự từ điển".

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}\left(\sum |w_i|\right)$**:
  - Với $N \le 1000$ từ và độ dài tối đa $30$, tổng số ký tự $\sum |w_i| \le 30,000$.
  - Mỗi nút Trie được tạo một lần khi chèn và thăm tối đa một lần khi DFS.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}\left(\sum |w_i|\right)$**:
  - Tối đa $30,000$ nút Trie (mỗi nút chứa mảng 26 tham chiếu), độ sâu Call Stack tối đa bằng độ dài từ lớn nhất ($\le 30$).

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Khi nào dùng Trie thay vì `HashSet`?**
   - Bất cứ khi nào bài toán liên quan đến **tiền tố liên tiếp** (*prefix*, *autocomplete*, *build word one char at a time*) trên bảng chữ cái nhỏ (`'a'..'z'`), Trie giúp kiểm tra mọi tiền tố trên đường đi trong $\mathcal{O}(1)$ mỗi bước mà không tốn bộ nhớ cắt chuỗi `substring()` liên tục.
2. **Chú ý từ khóa `private String best = "";`:**
   - Nếu chạy nhiều test case liên tiếp trên cùng một instance `Solution`, nhớ reset `best = "";` ở đầu `longestWord` (hoặc truyền mảng 1 phần tử / trả về từ `dfs`) để tránh rò rỉ trạng thái giữa các lần gọi.
