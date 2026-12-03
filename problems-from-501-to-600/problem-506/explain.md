# 📚 Giải thích Chi tiết Bài 712 - Minimum ASCII Delete Sum for Two Strings

**Mục tiêu:** Cho hai chuỗi `s1` và `s2` gồm các chữ cái tiếng Anh thường. Hãy tìm **tổng mã ASCII nhỏ nhất** của các ký tự cần xóa từ hai chuỗi để hai chuỗi còn lại trở nên giống hệt nhau.

---

## 🎯 Phân tích bài toán

### 1. Liên hệ với bài toán Chuỗi con chung dài nhất (LCS) / Edit Distance
- Khi xóa bớt ký tự ở cả `s1` và `s2` để thu được một chuỗi chung $T$, phần được **giữ lại** chính là một dãy con chung (Common Subsequence) của `s1` và `s2`.
- Tổng ASCII các ký tự bị xóa bằng:
  $$\text{TotalASCII}(s_1) + \text{TotalASCII}(s_2) - 2 \times \text{ASCII}(T)$$
- Do đó bài toán tương đương với việc tìm dãy con chung $T$ có **tổng mã ASCII lớn nhất** (Weighted LCS), hoặc giải trực tiếp bằng Quy hoạch động (DP) tính chi phí xóa tối thiểu trên tiền tố!

### 2. Công thức Quy hoạch động 2 chiều (2D DP)
Gọi $\text{dp}[i][j]$ là tổng mã ASCII nhỏ nhất cần xóa để biến tiền tố $s_1[0 \dots i-1]$ và $s_2[0 \dots j-1]$ thành giống nhau.

- **Trường hợp cơ sở (Base cases):**
  - $\text{dp}[0][0] = 0$
  - $\text{dp}[i][0] = \text{dp}[i-1][0] + s_1[i-1]$ (chuỗi $s_2$ rỗng $\implies$ phải xóa hết $s_1$)
  - $\text{dp}[0][j] = \text{dp}[0][j-1] + s_2[j-1]$ (chuỗi $s_1$ rỗng $\implies$ phải xóa hết $s_2$)

- **Công thức chuyển trạng thái (Transition):** Với $i \ge 1, j \ge 1$:
  - Nếu $s_1[i-1] == s_2[j-1]$: hai ký tự khớp nhau nên không cần xóa ký tự nào trong hai ký tự này:
    $$\text{dp}[i][j] = \text{dp}[i-1][j-1]$$
  - Nếu $s_1[i-1] \ne s_2[j-1]$: bắt buộc phải xóa ít nhất một trong hai ký tự cuối:
    $$\text{dp}[i][j] = \min\Big(\text{dp}[i-1][j] + s_1[i-1],\ \text{dp}[i][j-1] + s_2[j-1]\Big)$$

### 3. Tối ưu bộ nhớ xuống 1 chiều ($\mathcal{O}(N)$ Space)
Vì hàng $i$ chỉ phụ thuộc vào hàng $i-1$ ($\text{dp}[i-1][j-1]$ và $\text{dp}[i-1][j]$) và ô bên trái cùng hàng ($\text{dp}[i][j-1]$), ta chỉ cần một mảng 1D `dp[0..n]` cộng thêm biến `prevDiag` lưu giá trị chéo $\text{dp}[i-1][j-1]$ trước khi bị ghi đè!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: DP 2D bảng $M \times N$ | Cách 2: DP 1D tối ưu không gian ⭐ |
| :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(M \cdot N)$ | $\mathcal{O}(M \cdot N)$ |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(M \cdot N)$ ($\approx 4\text{ MB}$ khi $M=N=1000$) | **$\mathcal{O}(N)$** ($\approx 4\text{ KB}$) |
| **Đánh giá** | Dễ hình dung khi mới học DP | **Tối ưu bộ nhớ, chạy nhanh hơn nhờ cache locality** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

Ta chứng minh bằng quy nạp theo $i + j$:
1. **Cơ sở:** Khi $i = 0$ hoặc $j = 0$, chỉ có duy nhất một cách làm hai chuỗi bằng chuỗi rỗng là xóa toàn bộ chuỗi còn lại, nên $\text{dp}[i][0]$ và $\text{dp}[0][j]$ là chính xác.
2. **Bước quy nạp:** Xét tiền tố $s_1[0..i-1]$ và $s_2[0..j-1]$ ($i, j \ge 1$):
   - **Trường hợp $s_1[i-1] \ne s_2[j-1]$:** Không thể giữ đồng thời cả hai ký tự cuối vì khi đó ký tự cuối của hai chuỗi kết quả sẽ khác nhau. Vậy nghiệm tối ưu bắt buộc phải xóa $s_1[i-1]$ (tổng chi phí $\text{dp}[i-1][j] + s_1[i-1]$) hoặc xóa $s_2[j-1]$ (tổng chi phí $\text{dp}[i][j-1] + s_2[j-1]$). Lấy $\min$ hai nhánh chắc chắn thu được giá trị tối ưu.
   - **Trường hợp $s_1[i-1] == s_2[j-1]$:** Giữ lại cả hai ký tự cuối cho chi phí $\text{dp}[i-1][j-1]$. Mọi phương án xóa một trong hai ký tự cuối (ví dụ xóa $s_1[i-1]$) đều cho tổng chi phí $\ge \text{dp}[i-1][j] + c \ge \text{dp}[i-1][j-1]$ (do từ cặp $(s_1[0..i-2], s_2[0..j-1])$ để khớp tiếp hoặc xóa $s_2[j-1]$ thì chi phí chênh lệch không âm). Vì vậy $\text{dp}[i-1][j-1]$ luôn đạt giá trị nhỏ nhất.
3. Trong cài đặt 1D, trước khi cập nhật `dp[j]` ở hàng $i$, giá trị cũ của `dp[j]` chính là $\text{dp}[i-1][j]$, được lưu vào `temp` rồi chuyển thành `prevDiag` cho bước $j+1$ kế tiếp $\implies$ `prevDiag` luôn bằng đúng $\text{dp}[i-1][j-1]$. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Quy Hoạch Động 1D O(N) Space

### 💡 Thuật toán chi tiết
1. Đặt $m = s_1.\text{length}()$, $n = s_2.\text{length}()$.
2. Khởi tạo `int[] dp = new int[n + 1]`, điền hàng 0: `dp[j] = dp[j - 1] + s2.charAt(j - 1)`.
3. Với mỗi $i$ từ $1$ đến $m$:
   - Lưu `prevDiag = dp[0]` và cộng dồn `dp[0] += s1.charAt(i - 1)`.
   - Với mỗi $j$ từ $1$ đến $n$:
     - Lưu `temp = dp[j]`.
     - Nếu `s1.charAt(i - 1) == s2.charAt(j - 1)`: `dp[j] = prevDiag`.
     - Ngược lại: `dp[j] = Math.min(dp[j] + s1.charAt(i - 1), dp[j - 1] + s2.charAt(j - 1))`.
     - Cập nhật `prevDiag = temp`.
4. Trả về `dp[n]`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `s1 = "sea"`, `s2 = "eat"` (`'s'=115, 'e'=101, 'a'=97, 't'=116`):

| `dp` | `""` | `'e'` (101) | `'a'` (97) | `'t'` (116) |
| :--- | :---: | :---: | :---: | :---: |
| **`""`** | `0` | `101` | `198` | `314` |
| **`'s'` (115)** | `115` | `216` | `313` | `429` |
| **`'e'` (101)** | `216` | `115` (khớp `'e'`) | `212` | `328` |
| **`'a'` (97)** | `313` | `212` | `115` (khớp `'a'`) | **`231`** |

Kết quả cuối cùng ở ô dưới-phải là **`231`** (`115['s'] + 116['t'] = 231`).

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

### Cách 1: Quy hoạch động 1D $\mathcal{O}(N)$ Space ⭐ (Khuyên dùng)

```java
class Solution {
    public int minimumDeleteSum(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        // dp[j]: tổng ASCII nhỏ nhất cần xóa để s1[0..i-1] và s2[0..j-1] bằng nhau
        int[] dp = new int[n + 1];

        // Trường hợp cơ sở i = 0: phải xóa toàn bộ tiền tố của s2
        for (int j = 1; j <= n; j++) {
            dp[j] = dp[j - 1] + s2.charAt(j - 1);
        }

        for (int i = 1; i <= m; i++) {
            int c1 = s1.charAt(i - 1);
            int prevDiag = dp[0]; // Lưu giá trị dp[i - 1][j - 1]
            dp[0] += c1;          // Trường hợp j = 0: phải xóa toàn bộ tiền tố của s1

            for (int j = 1; j <= n; j++) {
                int temp = dp[j];
                int c2 = s2.charAt(j - 1);

                if (c1 == c2) {
                    // Hai ký tự giống nhau -> giữ lại, không tốn chi phí xóa
                    dp[j] = prevDiag;
                } else {
                    // Chọn xóa ký tự cuối của s1 hoặc của s2 sao cho tổng nhỏ hơn
                    dp[j] = Math.min(dp[j] + c1, dp[j - 1] + c2);
                }

                prevDiag = temp;
            }
        }

        return dp[n];
    }
}
```

---

### Cách 2 (Tham khảo): Quy hoạch động 2D trực quan $\mathcal{O}(M \cdot N)$ Space

```java
class Solution2D {
    public int minimumDeleteSum(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            dp[i][0] = dp[i - 1][0] + s1.charAt(i - 1);
        }
        for (int j = 1; j <= n; j++) {
            dp[0][j] = dp[0][j - 1] + s2.charAt(j - 1);
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.min(
                            dp[i - 1][j] + s1.charAt(i - 1),
                            dp[i][j - 1] + s2.charAt(j - 1)
                    );
                }
            }
        }

        return dp[m][n];
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`int prevDiag = dp[0]; dp[0] += c1;`**:
   - Trước khi bước vào vòng lặp cột `j` của hàng `i`, `dp[0]` đang chứa tổng ASCII của $s_1[0 \dots i-2]$ (chính là $\text{dp}[i-1][0]$). Ta giữ giá trị này vào `prevDiag` cho cột `j = 1`, rồi cộng thêm `c1` để `dp[0]` trở thành $\text{dp}[i][0]$.
2. **`int temp = dp[j];`**:
   - Lưu lại giá trị $\text{dp}[i-1][j]$ trước khi ghi đè bằng $\text{dp}[i][j]$, để cuối vòng lặp gán cho `prevDiag` dùng ở cột `j + 1`.
3. **`dp[j] = Math.min(dp[j] + c1, dp[j - 1] + c2);`**:
   - `dp[j]` bên vế phải vẫn đang là $\text{dp}[i-1][j]$ (xóa `c1`), còn `dp[j - 1]` đã được cập nhật thành $\text{dp}[i][j-1]$ (xóa `c2`).

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(M \times N)$**:
  - Với $M, N \le 1000$, tổng số phép tính tối đa là $10^6$, chạy trong khoảng $5-15\text{ ms}$.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(N)$**:
  - Chỉ dùng một mảng `int[n + 1]` duy nhất (có thể giảm xuống $\mathcal{O}(\min(M, N))$ bằng cách đổi chỗ `s1`, `s2` nếu `m < n`).

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Họ bài toán DP hai chuỗi kinh điển:**
   - **LeetCode 1143 - Longest Common Subsequence:** tối đa hóa độ dài dãy chung.
   - **LeetCode 583 - Delete Operation for Two Strings:** tối thiểu hóa *số lượng* ký tự xóa (mỗi ký tự xóa tính chi phí `1`).
   - **LeetCode 712 - Minimum ASCII Delete Sum:** tối thiểu hóa *tổng ASCII* ký tự xóa (mỗi ký tự xóa tính chi phí `c`).
   - Ba bài này có cấu trúc bảng DP gần như giống hệt nhau!
2. **Kiểm tra tràn số:**
   - Độ dài tối đa $1000$, mã ASCII `'z' = 122` $\implies$ tổng tối đa $2 \times 1000 \times 122 = 244,000$, hoàn toàn nằm gọn trong `int`.
