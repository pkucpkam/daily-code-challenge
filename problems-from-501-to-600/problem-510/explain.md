# 📚 Giải thích Chi tiết Bài 718 - Maximum Length of Repeated Subarray

**Mục tiêu:** Cho hai mảng số nguyên `nums1` và `nums2`. Hãy tìm **độ dài lớn nhất của một mảng con liên tiếp (contiguous subarray)** xuất hiện đồng thời trong cả hai mảng. (Đây chính là bài toán **Longest Common Substring** trên mảng số nguyên).

---

## 🎯 Phân tích bài toán

### 1. Phân biệt Subarray (liên tiếp) với Subsequence (không liên tiếp)
- Trong bài toán **LCS (Longest Common Subsequence)**, khi `nums1[i-1] != nums2[j-1]` ta lấy `max(dp[i-1][j], dp[i][j-1])`.
- Ngược lại, **Subarray** bắt buộc các phần tử phải **đứng liên tiếp nhau**. Do đó nếu định nghĩa trạng thái DP là:
  $$\text{dp}[i][j] = \text{độ dài mảng con chung dài nhất KẾT THÚC TẠI } \text{nums1}[i-1] \text{ và } \text{nums2}[j-1]$$
  thì:
  - Nếu `nums1[i - 1] == nums2[j - 1]`: nối dài đoạn chung ngay trước đó $\implies \text{dp}[i][j] = \text{dp}[i - 1][j - 1] + 1$.
  - Nếu `nums1[i - 1] != nums2[j - 1]`: đứt mạch liên tiếp $\implies \text{dp}[i][j] = 0$.
- Đáp án toàn cục không phải `dp[m][n]` mà là **$\max_{i, j} \text{dp}[i][j]$** trên toàn bộ bảng!

### 2. Tối ưu không gian xuống 1D $\mathcal{O}(\min(M, N))$
- Để tính $\text{dp}[i][j]$, ta **chỉ cần duy nhất** ô $\text{dp}[i - 1][j - 1]$ của hàng trước!
- Khi dùng mảng 1 chiều `dp[0..n]` và duyệt cột `j` **từ phải sang trái (`n` xuống `1`)**:
  - Tại thời điểm tính `dp[j]`, giá trị `dp[j - 1]` chưa bị cập nhật trong vòng lặp hiện tại nên chính xác bằng $\text{dp}[i - 1][j - 1]$!
  - Nếu `nums1.length < nums2.length`, ta hoán đổi hai mảng để kích thước mảng `dp` chỉ là $\min(M, N) + 1$.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: DP 2D `dp[m+1][n+1]` | Cách 2: DP 1D duyệt ngược ⭐ | Cách 3: Binary Search + Rolling Hash |
| :--- | :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(M \cdot N)$ | $\mathcal{O}(M \cdot N)$ | $\mathcal{O}((M + N) \log \min(M, N))$ |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(M \cdot N)$ ($\approx 4\text{ MB}$) | **$\mathcal{O}(\min(M, N))$ ($\approx 4\text{ KB}$)** | $\mathcal{O}(M + N)$ |
| **Đánh giá** | Tốn nhiều RAM hơn | **Đơn giản, cực nhanh, không rủi ro đụng độ Hash** | Tốt hơn khi $M, N > 10^4$, nhưng phức tạp hơn |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Định nghĩa trạng thái:** Với mọi $1 \le i \le m$, $1 \le j \le n$, gọi $L(i, j)$ là độ dài lớn nhất của hậu tố chung của `nums1[0..i-1]` và `nums2[0..j-1]`.
   - Nếu `nums1[i - 1] != nums2[j - 1]`, hậu tố chung dài nhất có độ dài $0$ ($L(i, j) = 0$).
   - Nếu `nums1[i - 1] == nums2[j - 1]`, bỏ phần tử cuối ở cả hai hậu tố sẽ thu được hậu tố chung dài nhất của `nums1[0..i-2]` và `nums2[0..j-2]`, nên $L(i, j) = L(i - 1, j - 1) + 1$.
2. **Tính hợp lệ của duyệt ngược 1D:** Trước khi chạy vòng lặp `j` ở hàng `i`, `dp[j]` chứa $L(i - 1, j)$ (với `dp[0] = 0`). Khi chạy `j` giảm dần từ `n` về `1`, lúc tính `dp[j]`, chỉ số `j - 1` chưa được chạm tới trong hàng `i` nên `dp[j - 1]` vẫn đang giữ $L(i - 1, j - 1)$. Do đó `dp[j]` được cập nhật chính xác thành $L(i, j)$.
3. Mọi mảng con chung bất kỳ của `nums1` và `nums2` đều phải kết thúc tại một cặp vị trí `(i - 1, j - 1)` nào đó, nên $\max_{i, j} L(i, j)$ chính là đáp án lớn nhất. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Quy Hoạch Động 1D Duyệt Ngược

### 💡 Thuật toán chi tiết
1. Nếu `nums1.length < nums2.length`, gọi `findLength(nums2, nums1)` để giữ mảng `nums2` ngắn hơn.
2. Tạo `int[] dp = new int[n + 1]` và `int maxLen = 0`.
3. Với `i` từ `1` đến `m`:
   - Với `j` từ `n` xuống `1`:
     - Nếu `nums1[i - 1] == nums2[j - 1]`: `dp[j] = dp[j - 1] + 1`, cập nhật `maxLen = Math.max(maxLen, dp[j])`.
     - Ngược lại: đặt `dp[j] = 0`.
4. Trả về `maxLen`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `nums1 = [1, 2, 3, 2, 1]`, `nums2 = [3, 2, 1, 4, 7]`:

| `nums1[i-1]` | `dp` (cho `j = 0..5`, ứng với `[-, 3, 2, 1, 4, 7]`) | `maxLen` |
| :---: | :--- | :---: |
| Khởi tạo | `[0, 0, 0, 0, 0, 0]` | `0` |
| `1` | `[0, 0, 0, 1, 0, 0]` (khớp `1` ở `j=3`) | `1` |
| `2` | `[0, 0, 1, 0, 0, 0]` (khớp `2` ở `j=2`) | `1` |
| `3` | `[0, 1, 0, 0, 0, 0]` (khớp `3` ở `j=1`) | `1` |
| `2` | `[0, 0, 2, 0, 0, 0]` (`3, 2`) | `2` |
| `1` | `[0, 0, 0, 3, 0, 0]` (`3, 2, 1`) | **`3`** ✅ |

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
class Solution {
    public int findLength(int[] nums1, int[] nums2) {
        // Đảm bảo nums2 là mảng ngắn hơn để tối ưu bộ nhớ DP về O(min(m, n))
        if (nums1.length < nums2.length) {
            return findLength(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int[] dp = new int[n + 1];
        int maxLen = 0;

        for (int i = 1; i <= m; i++) {
            // Duyệt ngược j từ n về 1 để sử dụng lại dp[j - 1] của hàng trước đó (i - 1)
            for (int j = n; j >= 1; j--) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[j] = dp[j - 1] + 1;
                    if (dp[j] > maxLen) {
                        maxLen = dp[j];
                    }
                } else {
                    // Mảng con phải liên tiếp -> khác nhau thì reset độ dài về 0
                    dp[j] = 0;
                }
            }
        }

        return maxLen;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`if (nums1.length < nums2.length) return findLength(nums2, nums1);`**:
   - Chắc chắn `n = nums2.length = min(m, n)`, giảm bộ nhớ mảng `dp` xuống mức thấp nhất có thể.
2. **`for (int j = n; j >= 1; j--)`**:
   - **Bắt buộc duyệt ngược**! Nếu duyệt xuôi `j` từ `1` đến `n`, `dp[j - 1]` sẽ bị ghi đè thành giá trị của hàng `i` hiện tại thay vì hàng `i - 1`, làm sai công thức!
3. **`else { dp[j] = 0; }`**:
   - **Rất quan trọng khi dùng mảng 1D:** nếu không gán `dp[j] = 0` khi hai phần tử khác nhau, `dp[j]` sẽ giữ lại giá trị cũ từ hàng `i - 1`, gây sai lệch cho hàng `i + 1`.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(M \times N)$**: Với $M, N \le 1000$, tối đa $10^6$ phép so sánh đơn giản, chạy cực nhanh trong khoảng $15-25\text{ ms}$.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(\min(M, N))$**: Chỉ dùng một mảng `int[n + 1]` tối đa $1001$ phần tử.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Cẩn thận 2 lỗi kinh điển khi nén DP từ 2D xuống 1D ở bài này:**
   - Quên duyệt ngược `j` (giống bài cái túi 0/1 Knapsack).
   - Quên `else { dp[j] = 0; }` để xóa trạng thái cũ của hàng trước.
2. **Câu hỏi mở rộng (Follow-up) nếu $M, N \le 10^5$:**
   - Khi $M \cdot N = 10^{10}$ quá lớn cho DP $\mathcal{O}(MN)$, hãy đề xuất **Binary Search trên độ dài kết quả $L \in [0, \min(M, N)]$** kết hợp **Rolling Hash (Rabin-Karp)** với hai modulo nguyên tố để kiểm tra trong $\mathcal{O}(M + N)$ xem có tồn tại mảng con chung độ dài $L$ hay không, đạt tổng thời gian $\mathcal{O}((M + N) \log \min(M, N))$.
