# 📚 Giải thích Chi tiết Bài 724 - Find Pivot Index

**Mục tiêu:** Cho mảng số nguyên `nums`. Hãy tìm **chỉ số trục (pivot index)** nhỏ nhất (nằm ngoài cùng bên trái) sao cho tổng các phần tử nằm hoàn toàn bên trái nó bằng tổng các phần tử nằm hoàn toàn bên phải nó (không tính phần tử tại chính vị trí `i`). Nếu không có, trả về `-1`.

---

## 🎯 Phân tích bài toán

### 1. Biểu diễn tổng bên phải qua tổng toàn mảng (`totalSum`)
Gọi `totalSum` là tổng tất cả phần tử trong `nums`.
Tại bất kỳ vị trí $i$ nào, mảng được chia làm 3 phần rời nhau:
- Phần bên trái (`0 .. i-1`): tổng là `leftSum`.
- Phần tử tại trục (`i`): giá trị `nums[i]`.
- Phần bên phải (`i+1 .. n-1`): tổng là `rightSum`.

Ta luôn có đẳng thức:
$$\text{totalSum} = \text{leftSum} + \text{nums}[i] + \text{rightSum}$$
Suy ra:
$$\text{rightSum} = \text{totalSum} - \text{leftSum} - \text{nums}[i]$$

Điều kiện cân bằng `leftSum == rightSum` trở thành:
$$\text{leftSum} == \text{totalSum} - \text{leftSum} - \text{nums}[i]$$

Nhờ công thức này, ta **không cần tạo mảng Prefix Sum** hay Suffix Sum $\implies$ bộ nhớ giảm từ $\mathcal{O}(N)$ xuống tuyệt đối **$\mathcal{O}(1)$**!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Mảng Prefix Sum | Cách 2: Tính `totalSum` + biến `leftSum` ⭐ |
| :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(N)$ | **$\mathcal{O}(1)$** |
| **Đánh giá** | Tốn thêm mảng phụ | **Tối ưu không gian, code ngắn gọn chuẩn mực** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Vòng lặp thứ nhất tính chính xác `totalSum` $= \sum_{k=0}^{N-1} \text{nums}[k]$.
2. Trong vòng lặp thứ hai từ `i = 0` đến `N - 1`, tại thời điểm kiểm tra `if`:
   - `leftSum` giữ đúng tổng $\sum_{k=0}^{i-1} \text{nums}[k]$ (bằng `0` khi `i == 0`, khớp quy ước biên trái).
   - Biểu thức `totalSum - leftSum - nums[i]` chính xác bằng $\sum_{k=i+1}^{N-1} \text{nums}[k]$ (bằng `0` khi `i == N - 1`, khớp quy ước biên phải).
3. Vì duyệt `i` tăng dần từ `0`, chỉ số đầu tiên thỏa mãn điều kiện chắc chắn là **pivot index nhỏ nhất (leftmost)**. Nếu hết vòng lặp không có vị trí nào thỏa mãn, trả về `-1`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Prefix Sum Không Gian O(1)

### 💡 Thuật toán chi tiết
1. Tính tổng toàn mảng `totalSum`.
2. Khởi tạo `leftSum = 0`.
3. Duyệt `i` từ `0` đến `nums.length - 1`:
   - Nếu `leftSum == totalSum - leftSum - nums[i]`, trả về `i`.
   - Cộng dồn `leftSum += nums[i]`.
4. Trả về `-1`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `nums = [1, 7, 3, 6, 5, 6]`, `totalSum = 28`:

| `i` | `nums[i]` | `leftSum` | `rightSum = 28 - leftSum - nums[i]` | `leftSum == rightSum`? |
| :---: | :---: | :---: | :---: | :---: |
| `0` | `1` | `0` | `28 - 0 - 1 = 27` | Không |
| `1` | `7` | `1` | `28 - 1 - 7 = 20` | Không |
| `2` | `3` | `8` | `28 - 8 - 3 = 17` | Không |
| `3` | `6` | `11` | `28 - 11 - 6 = 11` | **Có $\to$ Trả về `3`** ✅ |

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            // Tổng bên phải của chỉ số i bằng totalSum - leftSum - nums[i]
            if (leftSum == totalSum - leftSum - nums[i]) {
                return i;
            }
            leftSum += nums[i];
        }

        return -1;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`if (leftSum == totalSum - leftSum - nums[i]) return i;`**:
   - Kiểm tra điều kiện cân bằng **trước** khi cộng `nums[i]` vào `leftSum`, vì phần tử tại chính `i` không thuộc bên trái cũng không thuộc bên phải.
2. **`leftSum += nums[i];`**:
   - Sau khi xét xong vị trí `i`, cập nhật `leftSum` để chuẩn bị cho vị trí `i + 1`.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(N)$**: Duyệt mảng 2 lượt tuyến tính ($N \le 10^4$).

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(1)$**: Chỉ dùng 2 biến nguyên `totalSum` và `leftSum`.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Cẩn thận khi mảng có số âm (`Example 3: [2, 1, -1]`):**
   - Vì có số âm, ta **không thể** dùng kỹ thuật Two Pointers từ hai đầu tiến vào giữa như mảng toàn số dương; tổng toàn mảng + `leftSum` xử lý được cả số âm lẫn số dương và tìm ra chỉ số trái nhất chính xác.
2. **Bài toán tương đương:**
   - **LeetCode 1991 - Find the Middle Index in Array:** đề bài giống hệt 100%.
