# 📚 Giải thích Chi tiết Bài 703 - Kth Largest Element in a Stream

**Mục tiêu:** Thiết kế lớp `KthLargest` nhận số nguyên $k$ và mảng điểm ban đầu `nums`, sau đó xử lý liên tiếp các truy vấn `add(val)` — thêm điểm `val` vào luồng dữ liệu và trả về **điểm lớn thứ $k$** tính đến thời điểm hiện tại.

---

## 🎯 Phân tích bài toán

### 1. Vì sao chỉ cần giữ đúng $k$ phần tử lớn nhất?
- Luồng dữ liệu chỉ có thao tác **thêm phần tử** (không có thao tác xóa).
- Do đó, những phần tử nhỏ hơn ngưỡng "top $k$ lớn nhất hiện tại" **không bao giờ** có cơ hội trở thành phần tử lớn thứ $k$ trong tương lai!
- Nếu ta luôn duy trì một tập hợp chứa đúng **$k$ phần tử lớn nhất** từng thấy:
  - Phần tử **nhỏ nhất** trong nhóm $k$ phần tử lớn nhất đó chính xác là **phần tử lớn thứ $k$** của toàn bộ luồng dữ liệu!

### 2. Tại sao dùng Min-Heap kích thước $k$ (chứ không phải Max-Heap)?
- Nếu dùng **Max-Heap** chứa toàn bộ $M$ phần tử: mỗi lần `add(val)` muốn lấy phần tử lớn thứ $k$ phải `poll()` $k$ lần rồi đẩy lại, tốn $\mathcal{O}(k \log M)$ và $\mathcal{O}(M)$ bộ nhớ.
- Nếu dùng **Min-Heap** giới hạn kích thước tối đa $k$:
  - Đỉnh heap (`minHeap.peek()`) luôn là phần tử nhỏ nhất trong top $k$ $\implies$ truy xuất kết quả chỉ mất **$\mathcal{O}(1)$**!
  - Khi thêm `val`: nếu kích thước $< k$ thì thêm vào; nếu kích thước đã bằng $k$ và `val > minHeap.peek()` thì loại đỉnh cũ và đẩy `val` vào, mất **$\mathcal{O}(\log k)$**!
  - Bộ nhớ cố định chỉ là **$\mathcal{O}(k)$**, không phình to theo số lượng `add`.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Mảng sắp xếp + chèn (`List` + Binary Search) | Cách 2: Min-Heap kích thước $k$ (`PriorityQueue`) ⭐ |
| :--- | :--- | :--- |
| **Thời gian khởi tạo** | $\mathcal{O}(N \log N)$ | $\mathcal{O}(N \log k)$ |
| **Thời gian mỗi lệnh `add`** | $\mathcal{O}(N)$ (do dịch chuyển phần tử khi chèn vào `ArrayList`) | **$\mathcal{O}(\log k)$** |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(N + Q)$ | **$\mathcal{O}(k)$** |
| **Đánh giá** | Chậm khi số lượng `add` lớn ($Q \le 10^4$) | **Chuẩn mực vàng cho mọi bài toán Top-K trên Data Stream** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Bất biến (Invariant):** Sau mỗi lần gọi `add(val)` (và sau khi khởi tạo nếu $|nums| \ge k$), `minHeap` luôn chứa đúng $k$ phần tử lớn nhất trong tất cả các phần tử đã xuất hiện (hoặc toàn bộ phần tử nếu tổng số phần tử $< k$).
2. **Duy trì bất biến:**
   - Ràng buộc đảm bảo $1 \le k \le \text{nums.length} + 1$, nên ngay sau lần `add` đầu tiên (nếu `nums.length == k - 1`), kích thước `minHeap` luôn đạt $k$.
   - Khi `minHeap.size() == k`, gọi $x = \text{minHeap.peek()}$ là giá trị nhỏ nhất trong top $k$ hiện tại.
   - Nếu `val <= x`, `val` nhỏ hơn hoặc bằng tất cả $k$ phần tử trong heap, nên top $k$ lớn nhất không thay đổi.
   - Nếu `val > x`, `x` không còn nằm trong top $k$ lớn nhất nữa; thay `x` bằng `val` giữ nguyên kích thước $k$ và bảo toàn tập $k$ phần tử lớn nhất.
3. **Kết quả:** Phần tử nhỏ nhất trong tập $k$ phần tử lớn nhất chính là phần tử đứng thứ $k$ theo thứ tự giảm dần, tức `minHeap.peek()`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Min-Heap Kích Thước $k$

### 💡 Thuật toán chi tiết
1. Khởi tạo `this.k = k` và `PriorityQueue<Integer> minHeap = new PriorityQueue<>(k)`.
2. Trong hàm tạo `KthLargest(int k, int[] nums)`, duyệt từng `num` trong `nums` và gọi `add(num)`.
3. Trong hàm `add(int val)`:
   - Nếu `minHeap.size() < k`: gọi `minHeap.offer(val)`.
   - Ngược lại, nếu `val > minHeap.peek()`: gọi `minHeap.poll()` rồi `minHeap.offer(val)`.
   - Trả về `minHeap.peek()`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `k = 3`, `nums = [4, 5, 8, 2]`:

- Sau khởi tạo với `4, 5, 8, 2`:
  - Thêm `4, 5, 8` $\implies$ `minHeap = [4, 5, 8]`.
  - Xét `2`: vì `2 <= 4` (`peek()`), bỏ qua $\implies$ `minHeap = [4, 5, 8]`.
- Gọi các lệnh `add`:
  1. `add(3)`: `3 <= 4` $\implies$ không đổi, trả về **`4`**.
  2. `add(5)`: `5 > 4` $\implies$ bỏ `4`, thêm `5` $\implies$ `minHeap = [5, 5, 8]`, trả về **`5`**.
  3. `add(10)`: `10 > 5` $\implies$ bỏ `5`, thêm `10` $\implies$ `minHeap = [5, 8, 10]`, trả về **`5`**.
  4. `add(9)`: `9 > 5` $\implies$ bỏ `5`, thêm `9` $\implies$ `minHeap = [8, 9, 10]`, trả về **`8`**.
  5. `add(4)`: `4 <= 8` $\implies$ không đổi, trả về **`8`**.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
import java.util.PriorityQueue;

class KthLargest {
    private final int k;
    private final PriorityQueue<Integer> minHeap;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.minHeap = new PriorityQueue<>(k);

        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {
        if (minHeap.size() < k) {
            minHeap.offer(val);
        } else if (val > minHeap.peek()) {
            // Chỉ giữ đúng k phần tử lớn nhất -> loại bỏ phần tử nhỏ nhất hiện tại
            minHeap.poll();
            minHeap.offer(val);
        }

        return minHeap.peek();
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`this.minHeap = new PriorityQueue<>(k);`**:
   - `PriorityQueue` mặc định trong Java là **Min-Heap** (phần tử nhỏ nhất nằm ở đỉnh). Khởi tạo dung lượng ban đầu `k` giúp tránh cấp phát lại mảng bên trong heap.
2. **`if (minHeap.size() < k) minHeap.offer(val);`**:
   - Khi chưa đủ `k` phần tử (ví dụ `nums.length == k - 1`), cứ nạp thẳng phần tử vào heap.
3. **`else if (val > minHeap.peek())`**:
   - Chỉ khi `val` thực sự lớn hơn ngưỡng nhỏ nhất của top `k` thì mới cần thay thế; nếu `val <= minHeap.peek()`, bỏ qua ngay trong $\mathcal{O}(1)$ giúp tiết kiệm cả thao tác `poll` lẫn `offer`!
4. **`return minHeap.peek();`**:
   - Lấy phần tử lớn thứ $k$ ở đỉnh heap trong $\mathcal{O}(1)$.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **Khởi tạo:** $\mathcal{O}(N \log k)$ với $N = \text{nums.length}$.
- **Mỗi lần gọi `add`:** $\mathcal{O}(\log k)$ trong trường hợp xấu nhất (khi cần `poll` + `offer`), hoặc $\mathcal{O}(1)$ nếu `val <= minHeap.peek()`.
- **Tổng thời gian cho $Q$ truy vấn:** $\mathcal{O}((N + Q) \log k)$.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(k)$**:
  - `minHeap` luôn chứa tối đa đúng $k$ phần tử, không lưu toàn bộ luồng dữ liệu.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Quy tắc đối nghịch của Heap trong bài toán Top-K:**
   - Tìm **lớn thứ $k$ / top $k$ lớn nhất** $\implies$ dùng **Min-Heap** kích thước $k$.
   - Tìm **nhỏ thứ $k$ / top $k$ nhỏ nhất** $\implies$ dùng **Max-Heap** kích thước $k$.
2. **Tối ưu nhỏ nhưng đáng giá:**
   - Kiểm tra `else if (val > minHeap.peek())` trước khi `poll()`/`offer()` nhanh hơn hẳn việc `offer(val)` rồi `if (size > k) poll()` khi phần lớn dữ liệu mới nhỏ hơn đỉnh heap.
