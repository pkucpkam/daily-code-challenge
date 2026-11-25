# 📚 Giải thích Chi tiết Bài 700 - Search in a Binary Search Tree

**Mục tiêu:** Cho nút gốc `root` của một **Cây tìm kiếm nhị phân (Binary Search Tree - BST)** và một số nguyên `val`. Hãy tìm nút trong BST có giá trị bằng `val` và trả về cây con bắt đầu từ nút đó (trả về `null` nếu không tồn tại).

---

## 🎯 Phân tích bài toán

### 1. Tính chất bất biến của Cây tìm kiếm nhị phân (BST Invariant)
Tại mọi nút `node` trong BST:
- Toàn bộ giá trị nằm ở cây con bên trái (`node.left`) đều **nhỏ hơn** `node.val`.
- Toàn bộ giá trị nằm ở cây con bên phải (`node.right`) đều **lớn hơn** `node.val`.

### 2. Loại bỏ một nửa không gian tìm kiếm ở mỗi bước
Tại nút đang xét `root`:
- Nếu `root == null` hoặc `root.val == val` $\implies$ dừng ngay và trả về `root`.
- Nếu `val < root.val` $\implies$ `val` không thể nằm ở cây con bên phải $\implies$ đi sang `root.left`.
- Nếu `val > root.val` $\implies$ `val` không thể nằm ở cây con bên trái $\implies$ đi sang `root.right`.

Vì đường đi là **tuyến tính từ trên xuống dưới (tail recursion)** và không bao giờ cần quay lui (backtrack), ta có thể viết bằng vòng lặp `while` đơn giản để giảm bộ nhớ phụ xuống tuyệt đối $\mathcal{O}(1)$!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Duyệt lặp (`while`) ⭐ | Cách 2: Đệ quy (Recursive) |
| :--- | :--- | :--- |
| **Cơ chế** | Cập nhật con trỏ `root` trong vòng lặp `while` | Gọi đệ quy `searchBST(root.left/right, val)` |
| **Độ phức tạp Thời gian** | $\mathcal{O}(H)$ ($H$: chiều cao cây) | $\mathcal{O}(H)$ |
| **Độ phức tạp Bộ nhớ** | **$\mathcal{O}(1)$** | $\mathcal{O}(H)$ (Call Stack) |
| **Đánh giá** | **Tối ưu bộ nhớ, không lo `StackOverflowError` khi cây lệch** | Ngắn gọn nhưng tốn ngăn xếp gọi hàm |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Bất biến vòng lặp:** Nếu `val` tồn tại trong BST ban đầu, thì tại mỗi bước lặp, `val` chắc chắn nằm trong cây con có gốc là `root` hiện tại.
2. **Duy trì bất biến:**
   - Nếu `val < root.val`, theo định nghĩa BST mọi nút ở cây con phải đều có giá trị $> \text{root.val} > \text{val}$, nên `val` nếu tồn tại chỉ có thể nằm ở `root.left`. Gán `root = root.left` bảo toàn bất biến.
   - Tương tự, nếu `val > root.val`, `val` chỉ có thể nằm ở `root.right`. Gán `root = root.right` bảo toàn bất biến.
3. **Kết thúc:** Vì mỗi bước đều giảm độ sâu cây con còn lại đi ít nhất 1 và số nút hữu hạn ($N \le 5000$), vòng lặp chắc chắn dừng khi `root.val == val` (trả về đúng nút cần tìm) hoặc `root == null` (khẳng định không tồn tại `val` và trả về `null`). $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Duyệt Lặp BST O(1) Space

### 💡 Thuật toán chi tiết
1. Lặp chừng nào `root != null` và `root.val != val`:
   - Nếu `val < root.val`: `root = root.left;`
   - Ngược lại: `root = root.right;`
2. Trả về `root`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với cây `root = [4, 2, 7, 1, 3]` và `val = 2`:

```text
        4  <-- Bắt đầu: val (2) < 4 -> rẽ trái
       / \
      2   7  <-- Tại 2: root.val == 2 == val -> DỪNG!
     / \
    1   3
```
Trả về nút `2` (cây con `[2, 1, 3]`).

Với `val = 5`:
- Tại `4`: `5 > 4` $\implies$ sang phải tới `7`.
- Tại `7`: `5 < 7` $\implies$ sang trái tới `null`.
- Vòng lặp dừng, trả về `null`.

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
    public TreeNode searchBST(TreeNode root, int val) {
        // Duyệt lặp từ gốc xuống theo tính chất BST để đạt O(1) bộ nhớ
        while (root != null && root.val != val) {
            root = (val < root.val) ? root.left : root.right;
        }
        return root;
    }
}
```

---

### Cách 2 (Tham khảo): Đệ quy $\mathcal{O}(H)$ Space

```java
class SolutionRecursive {
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null || root.val == val) {
            return root;
        }
        return (val < root.val)
                ? searchBST(root.left, val)
                : searchBST(root.right, val);
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`while (root != null && root.val != val)`**:
   - Điều kiện kép: tiếp tục tìm nếu chưa chạm đáy (`null`) và chưa tìm thấy giá trị khớp `val`. Lưu ý phải kiểm tra `root != null` trước để tránh `NullPointerException`.
2. **`root = (val < root.val) ? root.left : root.right;`**:
   - Dựa vào phép so sánh với `root.val` để rẽ nhánh sang trái hoặc phải.
3. **`return root;`**:
   - Khi thoát vòng lặp, `root` hoặc là nút có `root.val == val`, hoặc là `null` nếu không tìm thấy.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(H)$**, với $H$ là chiều cao của BST:
  - **Cây cân bằng (Balanced BST):** $H = \mathcal{O}(\log N)$.
  - **Trường hợp xấu nhất (Cây suy biến thành danh sách liên kết):** $H = \mathcal{O}(N)$ ($N \le 5000$).

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(1)$**:
  - Cách làm lặp chỉ thay đổi biến con trỏ `root`, không tiêu tốn ngăn xếp đệ quy.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Ưu tiên giải pháp lặp khi bài toán là tail-recursion:**
   - Trong phỏng vấn, việc chuyển từ đệ quy sang `while` để giảm Space từ $\mathcal{O}(H)$ xuống $\mathcal{O}(1)$ luôn ghi điểm cao về kỹ năng tối ưu bộ nhớ.
2. **Cẩn thận thứ tự kiểm tra `null`:**
   - Luôn viết `root != null && root.val != val` (short-circuit evaluation) để đảm bảo an toàn tuyệt đối.
