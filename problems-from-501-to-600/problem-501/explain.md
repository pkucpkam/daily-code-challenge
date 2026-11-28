# 📚 Giải thích Chi tiết Bài 704 - Binary Search

**Mục tiêu:** Cho mảng số nguyên `nums` đã được sắp xếp tăng dần nghiêm ngặt và một số nguyên `target`. Hãy tìm chỉ số của `target` trong `nums` với độ phức tạp thời gian $\mathcal{O}(\log N)$, hoặc trả về `-1` nếu không tồn tại.

---

## 🎯 Phân tích bài toán

### 1. Tư tưởng Chia để trị (Divide & Conquer) trên mảng có thứ tự
- Vì mảng `nums` đã được sắp xếp tăng dần, khi xét phần tử đứng giữa `nums[mid]`:
  - Nếu `nums[mid] == target`: tìm thấy ngay kết quả tại `mid`.
  - Nếu `nums[mid] < target`: toàn bộ nửa bên trái `[left, mid]` đều nhỏ hơn `target` $\implies$ loại bỏ toàn bộ nửa trái, thu hẹp về `[mid + 1, right]`.
  - Nếu `nums[mid] > target`: toàn bộ nửa bên phải `[mid, right]` đều lớn hơn `target` $\implies$ loại bỏ toàn bộ nửa phải, thu hẹp về `[left, mid - 1]`.

### 2. Phòng tránh tràn số nguyên khi tính `mid`
- Thay vì viết `(left + right) / 2` (có thể tràn `int` nếu `left + right > Integer.MAX_VALUE`), ta luôn viết chuẩn mực:
  $$\text{mid} = \text{left} + \frac{\text{right} - \text{left}}{2}$$

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Duyệt tuần tự (Linear Search) | Cách 2: Tìm kiếm nhị phân lặp ⭐ | Cách 3: Tìm kiếm nhị phân đệ quy |
| :--- | :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(N)$ | **$\mathcal{O}(\log N)$** | $\mathcal{O}(\log N)$ |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(1)$ | **$\mathcal{O}(1)$** | $\mathcal{O}(\log N)$ (Call Stack) |
| **Đánh giá** | Vi phạm yêu cầu $\mathcal{O}(\log N)$ | **Tối ưu tuyệt đối cả thời gian lẫn bộ nhớ** | Tốn thêm bộ nhớ stack |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Bất biến vòng lặp:** Tại đầu mỗi bước lặp của `while (left <= right)`, nếu `target` tồn tại trong `nums` thì chỉ số của nó chắc chắn nằm trong đoạn đóng `[left, right]`.
2. **Duy trì bất biến:**
   - Ban đầu `left = 0, right = n - 1` bao phủ toàn bộ mảng.
   - Do `nums` tăng dần nghiêm ngặt: nếu `nums[mid] < target` thì $\forall i \in [\text{left}, \text{mid}]: \text{nums}[i] \le \text{nums}[\text{mid}] < \text{target}$, nên gán `left = mid + 1` bảo toàn bất biến. Tương tự khi `nums[mid] > target`, gán `right = mid - 1` bảo toàn bất biến.
3. **Tính dừng:** Ở mỗi bước không tìm thấy, kích thước đoạn `right - left + 1` giảm ít nhất một nửa (và ít nhất đi 1). Khi `left > right`, đoạn `[left, right]` rỗng $\implies$ khẳng định `target` không tồn tại và trả về `-1`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Tìm Kiếm Nhị Phân Lặp

### 💡 Thuật toán chi tiết
1. Khởi tạo `left = 0`, `right = nums.length - 1`.
2. Lặp trong khi `left <= right`:
   - Tính `int mid = left + (right - left) / 2;`.
   - Nếu `nums[mid] == target`: trả về `mid`.
   - Nếu `nums[mid] < target`: đặt `left = mid + 1`.
   - Ngược lại: đặt `right = mid - 1`.
3. Trả về `-1`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `nums = [-1, 0, 3, 5, 9, 12]`, `target = 9`:

| Bước | `left` | `right` | `mid` | `nums[mid]` | So sánh với `9` | Hành động |
| :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| 1 | `0` | `5` | `2` | `3` | `3 < 9` | `left = 2 + 1 = 3` |
| 2 | `3` | `5` | `4` | `9` | `9 == 9` | Trả về **`4`** ✅ |

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            // Tránh tràn số nguyên (left + right) khi chỉ số lớn
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`while (left <= right)`**:
   - Dùng dấu `<=` vì đoạn tìm kiếm là đoạn đóng `[left, right]`. Khi `left == right`, vẫn còn đúng 1 phần tử chưa kiểm tra.
2. **`int mid = left + (right - left) / 2;`**:
   - Tính chỉ số giữa an toàn, không bao giờ tràn `Integer.MAX_VALUE`.
3. **`left = mid + 1;` / `right = mid - 1;`**:
   - Do `nums[mid]` đã được kiểm tra không bằng `target`, phải bỏ hẳn `mid` ra khỏi khoảng tìm kiếm mới để tránh lặp vô tận khi đoạn còn 1–2 phần tử.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(\log N)$**:
  - Sau mỗi lần so sánh, kích thước vùng tìm kiếm giảm đi một nửa. Với $N = 10^4$, chỉ cần tối đa $\lceil \log_2(10^4) \rceil = 14$ bước lặp.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(1)$**:
  - Chỉ sử dụng 3 biến nguyên cục bộ (`left`, `right`, `mid`).

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Nhất quán quy ước khoảng tìm kiếm:**
   - Nếu chọn đoạn đóng `[left, right]`: `right = n - 1`, điều kiện `while (left <= right)`, cập nhật `left = mid + 1` và `right = mid - 1`.
   - Nếu chọn đoạn nửa mở `[left, right)`: `right = n`, điều kiện `while (left < right)`, cập nhật `left = mid + 1` và `right = mid`.
   - Không bao giờ trộn lẫn hai quy ước này để tránh lỗi lệch 1 đơn vị (off-by-one) hoặc vòng lặp vô tận!
