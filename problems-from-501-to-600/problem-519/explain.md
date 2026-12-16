# 📚 Giải thích Chi tiết Bài 733 - Flood Fill

**Mục tiêu:** Cho ma trận ảnh `image` kích thước $m \times n$, tọa độ xuất phát `(sr, sc)` và màu mới `color`. Hãy tô lại màu `color` cho điểm ảnh `(sr, sc)` cùng toàn bộ các điểm ảnh liên thông 4 hướng (trên, dưới, trái, phải) có cùng màu gốc với `image[sr][sc]`.

---

## 🎯 Phân tích bài toán

### 1. Duyệt đồ thị trên lưới (Grid Traversal / Flood Fill)
- Mỗi ô `(r, c)` là một đỉnh trong đồ thị, nối cạnh với 4 ô láng giềng ngang/dọc có cùng màu `originalColor = image[sr][sc]`.
- Khi bắt đầu từ `(sr, sc)`, ta có thể dùng **DFS (Đệ quy)** hoặc **BFS (Hàng đợi)** để loang ra toàn bộ thành phần liên thông cùng màu gốc và đổi trực tiếp giá trị các ô sang `color`.

### 2. Bẫy kinh điển cần tránh: `originalColor == color`
- Vì ta dùng chính thao tác đổi màu `image[r][c] = newColor` làm dấu hiệu "ô đã được thăm" (thay cho mảng `boolean[][] visited`):
  - Nếu `originalColor == color`, sau khi tô màu mới thì `image[r][c]` vẫn bằng `originalColor`!
  - Nếu không kiểm tra trước `if (originalColor == color) return image;`, thuật toán DFS/BFS sẽ đi qua đi lại giữa các ô mãi mãi dẫn đến `StackOverflowError` hoặc TLE!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: DFS Đệ quy tại chỗ ⭐ | Cách 2: BFS với `ArrayDeque` |
| :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(M \cdot N)$ | $\mathcal{O}(M \cdot N)$ |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(M \cdot N)$ (Call Stack tối đa $50 \times 50 = 2500$) | $\mathcal{O}(M \cdot N)$ (Hàng đợi) |
| **Đánh giá** | **Ngắn gọn nhất, trực quan, rất an toàn với $m, n \le 50$** | Thích hợp khi ma trận quá lớn sợ tràn Call Stack |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Nếu `originalColor == color`, không có ô nào cần thay đổi màu, trả về `image` nguyên bản là đúng.
2. Khi `originalColor != color`:
   - Mọi ô được tô từ `originalColor` thành `newColor` sẽ không bao giờ thỏa mãn điều kiện `image[r][c] == originalColor` nữa, nên mỗi ô trong thành phần liên thông của `(sr, sc)` được thăm và đổi màu **tối đa 1 lần** $\implies$ thuật toán chắc chắn dừng.
   - Mọi ô liên thông 4 hướng với `(sr, sc)` theo đường đi toàn màu `originalColor` đều lần lượt được gọi đệ quy và đổi thành `newColor`; các ô khác màu hoặc không kết nối 4 hướng (như góc dưới-phải trong Example 1) không bao giờ bị thay đổi. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): DFS Loang Tại Chỗ

### 💡 Thuật toán chi tiết
1. Lưu `originalColor = image[sr][sc]`.
2. Nếu `originalColor == color`, trả về `image` ngay lập tức.
3. Gọi `dfs(image, sr, sc, originalColor, color)`:
   - Nếu `(r, c)` vượt ngoài biên ma trận hoặc `image[r][c] != originalColor`, `return`.
   - Gán `image[r][c] = newColor`.
   - Đệ quy sang 4 ô láng giềng `(r + 1, c)`, `(r - 1, c)`, `(r, c + 1)`, `(r, c - 1)`.
4. Trả về `image`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `image = [[1,1,1], [1,1,0], [1,0,1]]`, `(sr, sc) = (1, 1)`, `color = 2`:

```text
Ban đầu (originalColor = 1):       Sau Flood Fill (color = 2):
[1, 1, 1]                          [2, 2, 2]
[1, 1, 0]   --- DFS từ (1,1) --->  [2, 2, 0]
[1, 0, 1]                          [2, 0, 1]  <-- Ô (2,2) không nối 4 hướng nên giữ nguyên 1
```

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

### Cách 1: DFS Đệ quy tại chỗ ⭐ (Khuyên dùng)

```java
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];

        // Nếu màu mới trùng màu gốc thì không cần tô lại (tránh vòng lặp đệ quy vô tận)
        if (originalColor == color) {
            return image;
        }

        dfs(image, sr, sc, originalColor, color);
        return image;
    }

    private void dfs(int[][] image, int r, int c, int originalColor, int newColor) {
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length || image[r][c] != originalColor) {
            return;
        }

        image[r][c] = newColor;

        dfs(image, r + 1, c, originalColor, newColor);
        dfs(image, r - 1, c, originalColor, newColor);
        dfs(image, r, c + 1, originalColor, newColor);
        dfs(image, r, c - 1, originalColor, newColor);
    }
}
```

---

### Cách 2 (Tham khảo): BFS dùng `ArrayDeque`

```java
import java.util.ArrayDeque;
import java.util.Queue;

class SolutionBFS {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];
        if (originalColor == color) {
            return image;
        }

        int m = image.length, n = image[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{sr, sc});
        image[sr][sc] = color;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            for (int[] d : DIRS) {
                int nr = curr[0] + d[0];
                int nc = curr[1] + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && image[nr][nc] == originalColor) {
                    image[nr][nc] = color;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        return image;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`if (originalColor == color) return image;`**:
   - Điều kiện chặn tối quan trọng giúp tránh lặp vô tận khi màu mới trùng với màu ban đầu.
2. **`if (r < 0 || r >= image.length || c < 0 || c >= image[0].length || image[r][c] != originalColor) return;`**:
   - Gộp kiểm tra biên lưới và điều kiện đồng màu vào một câu lệnh phòng thủ ở đầu hàm `dfs`.
3. **`image[r][c] = newColor;`**:
   - Đánh dấu đã thăm bằng cách tô màu mới **trước** khi gọi đệ quy 4 hướng để các nhánh lân cận không quay lại ô này.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(M \times N)$**: Với $M, N \le 50$, mỗi ô được thăm tối đa 1 lần ($\le 2500$ ô).

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(M \times N)$**: Độ sâu tối đa của ngăn xếp đệ quy (Call Stack) trong trường hợp toàn bộ ma trận có cùng một màu là $M \times N \le 2500$.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Luôn tự kiểm tra trường hợp `newColor == originalColor`:**
   - Đây là lỗi phổ biến nhất khiến ứng viên rớt test Example 2 khi không dùng mảng `visited` riêng.
2. **Với BFS, luôn đổi màu NGAY KHI đưa vào Queue (`offer`):**
   - Không đợi lúc `poll()` mới đổi màu, vì nếu đợi đến lúc `poll()` thì cùng một ô có thể bị đẩy vào Queue nhiều lần bởi các ô láng giềng khác nhau!
