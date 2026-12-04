# 📚 Giải thích Chi tiết Bài 713 - Subarray Product Less Than K

**Mục tiêu:** Cho mảng số nguyên dương `nums` ($\text{nums}[i] \ge 1$) và số nguyên $k$. Hãy đếm số lượng **mảng con liên tiếp** có tích các phần tử **nhỏ hơn hẳn** $k$ (`product < k`).

---

## 🎯 Phân tích bài toán

### 1. Tính đơn điệu của tích trên mảng số nguyên dương
- Vì mọi phần tử đều nguyên dương ($\text{nums}[i] \ge 1$):
  - Khi mở rộng mảng con sang phải (nhân thêm phần tử mới), tích **không giảm**.
  - Khi thu hẹp mảng con từ bên trái (chia bớt phần tử đầu), tích **không tăng**.
- Nhờ tính đơn điệu này, ta có thể dùng kỹ thuật **Cửa sổ trượt (Sliding Window)** kết hợp **Hai con trỏ (`left`, `right`)**!

### 2. Công thức đếm nhanh số mảng con kết thúc tại `right`
Giả sử với một vị trí `right` cố định, ta tìm được chỉ số `left` nhỏ nhất sao cho tích đoạn `[left .. right]` nhỏ hơn $k$.
- Khi đó, **mọi** mảng con kết thúc tại `right` và bắt đầu tại $j \in [\text{left}, \text{right}]$ đều là tập con của `[left .. right]` nên có tích $\le \text{product}[\text{left}..\text{right}] < k$.
- Số lượng mảng con hợp lệ kết thúc tại `right` chính xác là:
  $$\text{right} - \text{left} + 1$$
- Cộng dồn giá trị này qua mọi `right` từ $0$ đến $N - 1$, ta đếm được **đúng một lần** mọi mảng con hợp lệ trong toàn mảng!

### 3. Trường hợp biên `k <= 1`
- Vì $\text{nums}[i] \ge 1$, tích của bất kỳ mảng con khác rỗng nào luôn $\ge 1$.
- Do đề yêu cầu tích **nhỏ hơn hẳn** $k$ (`< k`), nếu $k \le 1$ thì kết quả chắc chắn bằng `0`. Kiểm tra sớm `if (k <= 1) return 0;` giúp vòng lặp `while (product >= k)` luôn dừng an toàn (tối đa khi `left == right + 1`, lúc đó `product == 1 < k`).

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Duyệt mọi cặp `(l, r)` | Cách 2: Prefix Log + Binary Search | Cách 3: Sliding Window (Two Pointers) ⭐ |
| :--- | :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(N^2)$ (TLE với $N = 3 \times 10^4$) | $\mathcal{O}(N \log N)$ (rủi ro sai số dấu phẩy động) | **$\mathcal{O}(N)$** |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(1)$ | $\mathcal{O}(N)$ | **$\mathcal{O}(1)$** |
| **Đánh giá** | Quá chậm | Phức tạp và nhạy cảm độ chính xác `double` | **Tối ưu tuyệt đối, chính xác nguyên học 100%** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Tính bất biến của `left`:** Trước khi xét `right`, `product` là tích của đoạn `[left .. right - 1]` và thỏa mãn `product < k` (hoặc `left == right` với `product == 1 < k` vì $k \ge 2$).
2. Sau khi nhân `product *= nums[right]`, vòng lặp `while (product >= k)` đẩy `left` tăng dần. Do khi `left` vượt quá `right` (`left == right + 1`), mọi phần tử vừa nhân vào đều đã bị chia ra, nên `product == 1 < k` $\implies$ vòng lặp chắc chắn dừng.
3. Gọi $L(r)$ là giá trị `left` sau vòng `while` tại bước `right = r`.
   - Theo định nghĩa vòng `while`, tích đoạn $[L(r), r]$ nhỏ hơn $k$.
   - Nếu $L(r) > 0$, chắc chắn ở bước trước khi dịch `left`, tích đoạn $[L(r) - 1, r] \ge k$. Vì các phần tử $\ge 1$, mọi $j < L(r)$ đều cho tích đoạn $[j, r] \ge k$ (không hợp lệ).
   - Mọi $j \in [L(r), r]$ đều cho tích đoạn $[j, r] \le \text{product}[L(r)..r] < k$ (hợp lệ).
4. Mỗi mảng con hợp lệ $[l, r]$ có duy nhất một đầu mút phải $r$, nên được đếm đúng một lần tại bước `right = r`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Sliding Window O(N) Time, O(1) Space

### 💡 Thuật toán chi tiết
1. Nếu `k <= 1`, trả về `0`.
2. Khởi tạo `left = 0`, `product = 1`, `count = 0`.
3. Duyệt `right` từ `0` đến `nums.length - 1`:
   - `product *= nums[right]`.
   - Trong khi `product >= k`: chia `product /= nums[left]` và tăng `left++`.
   - Cộng `count += right - left + 1`.
4. Trả về `count`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `nums = [10, 5, 2, 6], k = 100`:

| `right` | `nums[right]` | `product` sau nhân | Thu hẹp `left` | Cửa sổ `[left..right]` | Đóng góp `right - left + 1` | `count` |
| :---: | :---: | :---: | :--- | :---: | :---: | :---: |
| `0` | `10` | `10` | Không | `[10]` | `0 - 0 + 1 = 1` | `1` |
| `1` | `5` | `50` | Không | `[10, 5]` | `1 - 0 + 1 = 2` (`[5]`, `[10,5]`) | `3` |
| `2` | `2` | `100` | `100 >= 100` $\implies$ chia `10`, `left=1`, `product=10` | `[5, 2]` | `2 - 1 + 1 = 2` (`[2]`, `[5,2]`) | `5` |
| `3` | `6` | `60` | Không | `[5, 2, 6]` | `3 - 1 + 1 = 3` (`[6]`, `[2,6]`, `[5,2,6]`) | **`8`** |

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        // Vì mọi phần tử nums[i] >= 1 nên tích bất kỳ luôn >= 1, không thể nhỏ hơn hẳn k <= 1
        if (k <= 1) {
            return 0;
        }

        int left = 0;
        int product = 1;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {
            product *= nums[right];

            // Thu hẹp cửa sổ từ bên trái cho đến khi tích nhỏ hơn hẳn k
            while (product >= k) {
                product /= nums[left];
                left++;
            }

            // Mọi mảng con kết thúc tại right và bắt đầu trong [left..right] đều hợp lệ
            count += right - left + 1;
        }

        return count;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`if (k <= 1) return 0;`**:
   - Ngăn lỗi `left` vượt quá `right + 1` khi `k = 0` hoặc `k = 1`.
2. **`product *= nums[right];`**:
   - Trước phép nhân này, `product < k <= 10^6`, và `nums[right] <= 1000`, nên `product` tối đa đạt $10^9 < 2^{31} - 1$ — không bao giờ bị tràn số nguyên `int` 32-bit.
3. **`count += right - left + 1;`**:
   - Khi `left == right + 1` (tức chính phần tử `nums[right]` đã $\ge k$), biểu thức tự động cộng `0` rất gọn gàng.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(N)$**:
  - Con trỏ `right` đi từ $0$ đến $N - 1$, con trỏ `left` chỉ tăng và đi tối đa $N$ bước trong toàn bộ quá trình chạy (Amortized $\mathcal{O}(1)$ mỗi bước).

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(1)$**:
  - Chỉ sử dụng các biến nguyên `left`, `right`, `product`, `count`.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Khi nào dùng được Sliding Window cho bài đếm mảng con?**
   - Chỉ khi hàm mục tiêu có **tính đơn điệu** khi mở rộng/thu hẹp cửa sổ (ví dụ mảng toàn số dương với tổng/tích). Nếu mảng có số âm hoặc số `0`, cửa sổ trượt chuẩn sẽ mất tính đơn điệu và phải chuyển sang Prefix Sum + HashMap / Divide & Conquer.
2. **Kiểm tra tràn số cho biến `product`:**
   - Luôn chứng minh cho người phỏng vấn biết giá trị lớn nhất của `product` là $(k - 1) \times \max(\text{nums}[i]) \le 10^9$, nằm trong giới hạn `int`.
