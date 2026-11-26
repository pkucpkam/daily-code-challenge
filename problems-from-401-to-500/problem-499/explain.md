# 📚 Giải thích Chi tiết Bài 701 - Insert into a Binary Search Tree

**Mục tiêu:** Cho nút gốc `root` của một **Cây tìm kiếm nhị phân (BST)** và một giá trị `val` (được đảm bảo chưa tồn tại trong cây). Hãy chèn `val` vào cây sao cho cấu trúc kết quả vẫn là một BST hợp lệ và trả về `root`.

---

## 🎯 Phân tích bài toán

### 1. Chèn tại vị trí lá trống (Leaf Insertion)
- Bài toán cho phép trả về **bất kỳ** cấu trúc BST hợp lệ nào sau khi chèn, vì vậy ta không cần xoay cây phức tạp (như AVL hay Red-Black Tree).
- Cách đơn giản và tự nhiên nhất là đi theo quy tắc tìm kiếm của BST từ gốc xuống dưới cho đến khi gặp một nhánh trống (`null`) đúng chỗ, rồi gắn nút lá mới `new TreeNode(val)` vào đúng vị trí đó:
  - Nếu cây ban đầu rỗng (`root == null`) $\implies$ trả về `new TreeNode(val)`.
  - Nếu `val < curr.val`:
    - Nếu `curr.left == null` $\implies$ gán `curr.left = new TreeNode(val)` và kết thúc.
    - Ngược lại $\implies$ di chuyển `curr = curr.left`.
  - Nếu `val > curr.val`:
    - Nếu `curr.right == null` $\implies$ gán `curr.right = new TreeNode(val)` và kết thúc.
    - Ngược lại $\implies$ di chuyển `curr = curr.right`.

### 2. Tại sao chèn ở nút lá luôn giữ nguyên tính chất BST?
- Toàn bộ các nút tổ tiên trên đường đi từ `root` tới vị trí chèn mới đều đã được kiểm tra so sánh với `val`:
  - Mọi tổ tiên mà ta rẽ trái tại đó đều có giá trị $> \text{val}$.
  - Mọi tổ tiên mà ta rẽ phải tại đó đều có giá trị $< \text{val}$.
- Các nút ở những nhánh khác không hề bị thay đổi mối quan hệ thứ tự. Do đó khi đặt `new TreeNode(val)` vào đúng vị trí lá trống, thứ tự trung thứ tự (In-order Traversal) của toàn cây vẫn tăng dần nghiêm ngặt!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Duyệt lặp (`while`) ⭐ | Cách 2: Đệ quy (Recursive) |
| :--- | :--- | :--- |
| **Cơ chế** | Dùng con trỏ `curr` đi xuống tìm chỗ `null` rồi gắn nút mới | `root.left = insertIntoBST(root.left, val)` hoặc `root.right = ...` |
| **Độ phức tạp Thời gian** | $\mathcal{O}(H)$ ($H$: chiều cao cây) | $\mathcal{O}(H)$ |
| **Độ phức tạp Bộ nhớ** | **$\mathcal{O}(1)$** | $\mathcal{O}(H)$ (Call Stack) |
| **Đánh giá** | **Tối ưu bộ nhớ $\mathcal{O}(1)$, tránh tràn stack khi cây lệch $10^4$ nút** | Rất ngắn gọn (5-6 dòng), dễ viết |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Tính dừng:** Tại mỗi bước lặp, `curr` di chuyển xuống một tầng sâu hơn của cây. Do số nút của cây hữu hạn ($N \le 10^4$), chắc chắn sẽ chạm tới `curr.left == null` hoặc `curr.right == null` và thoát vòng lặp qua `break`.
2. **Bảo toàn bất biến BST:**
   - Gọi $P = (u_0, u_1, \dots, u_k)$ là đường đi từ gốc $u_0 = \text{root}$ đến nút cha $u_k$ nơi gắn nút mới $v$ (`val`).
   - Với mọi $u_i \in P$:
     - Nếu $v$ nằm trong cây con trái của $u_i$, ta đã rẽ trái tại $u_i \implies \text{val} < u_i.\text{val}$.
     - Nếu $v$ nằm trong cây con phải của $u_i$, ta đã rẽ phải tại $u_i \implies \text{val} > u_i.\text{val}$.
   - Không có nút nào khác có $v$ làm hậu duệ. Vì vậy mọi cặp (tổ tiên, hậu duệ) đều thỏa mãn định nghĩa BST, và nút gốc `root` ban đầu không thay đổi (khi `root != null`). $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Chèn Lặp BST O(1) Space

### 💡 Thuật toán chi tiết
1. Nếu `root == null`, trả về `new TreeNode(val)`.
2. Khởi tạo `TreeNode curr = root`.
3. Trong vòng lặp `while (true)`:
   - Nếu `val < curr.val`:
     - Nếu `curr.left == null`: gán `curr.left = new TreeNode(val)` rồi `break`.
     - Ngược lại: `curr = curr.left`.
   - Ngược lại (`val > curr.val` do các giá trị là phân biệt):
     - Nếu `curr.right == null`: gán `curr.right = new TreeNode(val)` rồi `break`.
     - Ngược lại: `curr = curr.right`.
4. Trả về `root`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `root = [4, 2, 7, 1, 3]` và `val = 5`:

```text
Bước 1: curr = 4. Vì 5 > 4 và curr.right (7) != null -> đi sang 7.
Bước 2: curr = 7. Vì 5 < 7 và curr.left == null -> chèn 5 vào curr.left!

        4
       / \
      2   7
     / \ /
    1  3 5  <-- Nút mới được chèn tại đây
```
Trả về `root = [4, 2, 7, 1, 3, 5]`.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

### Cách 1: Duyệt lặp $\mathcal{O}(1)$ Space ⭐ (Khuyên dùng)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        // Trường hợp cây rỗng: nút mới chính là gốc của cây
        if (root == null) {
            return new TreeNode(val);
        }

        TreeNode curr = root;
        while (true) {
            if (val < curr.val) {
                if (curr.left == null) {
                    curr.left = new TreeNode(val);
                    break;
                }
                curr = curr.left;
            } else {
                if (curr.right == null) {
                    curr.right = new TreeNode(val);
                    break;
                }
                curr = curr.right;
            }
        }

        return root;
    }
}
```

---

### Cách 2 (Tham khảo): Đệ quy $\mathcal{O}(H)$ Space

```java
class SolutionRecursive {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }
        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        } else {
            root.right = insertIntoBST(root.right, val);
        }
        return root;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`if (root == null) return new TreeNode(val);`**:
   - Xử lý trường hợp biên quan trọng khi cây ban đầu có `0` nút (ràng buộc `0 <= số nút <= 10⁴`).
2. **`TreeNode curr = root;`**:
   - Dùng con trỏ phụ `curr` để di chuyển xuống cây mà vẫn giữ nguyên tham chiếu `root` ban đầu để trả về ở cuối hàm.
3. **`if (curr.left == null) { curr.left = new TreeNode(val); break; }`**:
   - Khi nhánh đích đang trống, gắn trực tiếp nút mới làm con của `curr` và thoát vòng lặp.
4. **`return root;`**:
   - Trả về gốc cây ban đầu sau khi đã gắn nút mới.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(H)$**, với $H$ là chiều cao của BST:
  - **Cây cân bằng:** $\mathcal{O}(\log N)$.
  - **Cây lệch hoàn toàn (trường hợp xấu nhất):** $\mathcal{O}(N)$ với $N \le 10^4$.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(1)$**:
  - Chỉ sử dụng một con trỏ phụ `curr`, không tốn bộ nhớ ngăn xếp đệ quy.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Chú ý ràng buộc cây rỗng (`root == null`):**
   - Khác với bài 700 (`1 <= N <= 5000`), bài 701 cho phép `N = 0` (`Example 3` hoặc cây rỗng). Luôn kiểm tra `if (root == null)` đầu tiên!
2. **Đệ quy vs. Lặp với $N = 10^4$:**
   - Nếu cây bị lệch thành đường thẳng dài $10^4$ nút, giải pháp lặp $\mathcal{O}(1)$ bộ nhớ an toàn hơn hẳn giải pháp đệ quy dùng Call Stack.
3. **Mở rộng:**
   - Trong thực tế (như `TreeMap` của Java dùng Red-Black Tree), sau khi chèn nút lá như trên, cấu trúc tự cân bằng sẽ thực hiện đổi màu và xoay cây để giữ chiều cao luôn là $\mathcal{O}(\log N)$.
