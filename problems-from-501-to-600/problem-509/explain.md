# 📚 Giải thích Chi tiết Bài 717 - 1-bit and 2-bit Characters

**Mục tiêu:** Có hai loại ký tự đặc biệt: ký tự 1-bit (`0`) và ký tự 2-bit (`10` hoặc `11`). Cho mảng nhị phân `bits` kết thúc bằng `0`, hãy xác định xem ký tự cuối cùng **bắt buộc** có phải là ký tự 1-bit (`0`) hay không.

---

## 🎯 Phân tích bài toán

### 1. Tính giải mã duy nhất (Prefix-Free Code)
Bộ mã $\{0, 10, 11\}$ là một **mã tiền tố (prefix code)** — không có mã nào là phần đầu của mã khác:
- Gặp `0` ở đầu một ký tự $\implies$ chắc chắn là ký tự 1-bit (`0`), nhảy `1` bước.
- Gặp `1` ở đầu một ký tự $\implies$ chắc chắn là ký tự 2-bit (`10` hoặc `11`), nhảy `2` bước.

Do đó, mọi mảng hợp lệ đều chỉ có **duy nhất một cách giải mã**.

### 2. Mẹo tối ưu cực nhanh: Đếm số bit `1` liên tiếp trước bit `0` cuối cùng
Quan sát quan trọng:
- Mọi bit `0` (dù thuộc ký tự `0` hay đuôi của `10`) đều **luôn nằm ở cuối của một ký tự**, không bao giờ có thể là bit mở đầu của một ký tự 2-bit (`10`, `11`).
- Giả sử bit `0` áp chót (gần cuối nhất) nằm ở chỉ số $k < N - 1$. Khi đó phần tiền tố `bits[0..k]` chắc chắn kết thúc trọn vẹn tại vị trí $k$.
- Phần còn lại sau vị trí $k$ cho đến trước bit cuối cùng là một dãy toàn số `1` (`bits[k+1 .. N-2]`) có độ dài `ones`:
  - Vì không có số `0` nào ở giữa, các số `1` này chỉ có thể ghép đôi từng cặp `11` với nhau!
  - Nếu `ones` **chẵn**: toàn bộ chúng tạo thành `ones / 2` ký tự `11` $\implies$ bit `0` cuối cùng đứng riêng là ký tự 1-bit (`true`).
  - Nếu `ones` **lẻ**: còn dư đúng 1 bit `1` ở `bits[N - 2]`, bắt buộc ghép với bit `0` cuối thành `10` (`false`).

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Duyệt xuôi từ đầu mảng (`i += bits[i] + 1`) | Cách 2: Đếm dãy bit `1` từ cuối mảng ⭐ |
| :--- | :--- | :--- |
| **Thời gian chạy** | Luôn duyệt hết $\mathcal{O}(N)$ phần tử | Tệ nhất $\mathcal{O}(N)$ (khi toàn số `1`), trung bình **$\mathcal{O}(1)$** (dừng ngay khi gặp `0`) |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ |
| **Đánh giá** | Dễ nghĩ, trực quan | **Nhanh hơn trong thực tế, thể hiện tư duy phân tích sâu** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Xét mọi chỉ số $k$ có $\text{bits}[k] = 0$. Trong cách giải mã duy nhất từ trái sang phải, tại bước xử lý chạm tới vị trí $k$:
   - Hoặc bước trước đó nhảy từ $k-1$ ($\text{bits}[k-1] = 1$) sang $k+1$ (khi đó $\text{bits}[k]$ là bit thứ hai của ký tự `10`).
   - Hoặc con trỏ giải mã dừng đúng tại $k$ ($\text{bits}[k] = 0$, tức ký tự 1-bit `0`), rồi nhảy sang $k+1$.
   - Trong cả hai khả năng, việc giải mã tiền tố `bits[0..k]` luôn dừng hoàn toàn tại ranh giới sau chỉ số $k$.
2. Áp dụng nhận xét này cho chỉ số $k$ lớn nhất nhỏ hơn $N - 1$ mà $\text{bits}[k] = 0$ (hoặc $k = -1$ nếu không có bit `0` nào khác ngoài bit cuối).
3. Đoạn `bits[k+1 .. N-2]` chỉ gồm toàn bit `1`, độ dài `ones = (N - 2) - k`. Vì mọi ký tự bắt đầu bằng `1` đều có độ dài 2, việc nhảy 2 bước liên tiếp từ $k+1$ sẽ dừng tại `N - 1` (bit cuối là `0` đứng riêng) khi và chỉ khi `ones` chia hết cho 2. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Đếm Bit `1` Liên Tiếp Từ Cuối

### 💡 Thuật toán chi tiết
1. Khởi tạo `ones = 0`, `i = bits.length - 2` (vị trí ngay trước bit `0` cuối cùng).
2. Lặp trong khi `i >= 0 && bits[i] == 1`:
   - Tăng `ones++` và giảm `i--`.
3. Trả về `ones % 2 == 0` (hoặc `(ones & 1) == 0`).

---

### 📊 Minh họa trực quan (Visual Walkthrough)

1. `bits = [1, 0, 0]`:
   - `i = 1`: `bits[1] == 0` $\implies$ dừng ngay! `ones = 0` (chẵn) $\implies$ **`true`** (`[10]`, `[0]`).
2. `bits = [1, 1, 1, 0]`:
   - `i = 2, 1, 0` đều bằng `1` $\implies$ `ones = 3` (lẻ) $\implies$ **`false`** (`[11]`, `[10]`).

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

### Cách 1: Đếm ngược từ cuối mảng ⭐ (Khuyên dùng)

```java
class Solution {
    public boolean isOneBitCharacter(int[] bits) {
        // Mọi bit 0 đứng trước bit cuối đều kết thúc một ký tự, nên chỉ dãy bit 1 liên tiếp ngay trước bit 0 cuối cùng mới quyết định kết quả.
        int ones = 0;
        int i = bits.length - 2;

        while (i >= 0 && bits[i] == 1) {
            ones++;
            i--;
        }

        // Nếu số lượng bit 1 liên tiếp là chẵn, chúng tự ghép cặp (11); bit 0 cuối cùng đứng một mình (true).
        // Nếu lẻ, bit 1 thừa sẽ ghép với bit 0 cuối tạo thành ký tự 2-bit (10) -> false.
        return ones % 2 == 0;
    }
}
```

---

### Cách 2 (Tham khảo): Duyệt xuôi từ đầu mảng

```java
class SolutionForward {
    public boolean isOneBitCharacter(int[] bits) {
        int i = 0;
        while (i < bits.length - 1) {
            i += bits[i] + 1; // Nếu bits[i] == 0 tăng 1; nếu bits[i] == 1 tăng 2
        }
        return i == bits.length - 1;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`int i = bits.length - 2;`**:
   - Bỏ qua `bits[bits.length - 1]` (luôn là `0`) và bắt đầu kiểm tra từ phần tử ngay bên trái nó. Nếu mảng chỉ có 1 phần tử `[0]`, `i = -1`, vòng lặp không chạy và trả về `0 % 2 == 0` (`true`).
2. **`while (i >= 0 && bits[i] == 1)`**:
   - Đếm độ dài đoạn bit `1` liên tiếp trước bit `0` cuối cùng; gặp `0` hoặc hết mảng là dừng ngay.
3. **`return ones % 2 == 0;`**:
   - Chẵn trả `true`, lẻ trả `false`.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **Tệ nhất:** $\mathcal{O}(N)$ (khi mảng có dạng `[1, 1, ..., 1, 0]`).
- **Trung bình:** $\mathcal{O}(1)$ (chỉ xét vài phần tử cuối trước khi gặp `0`).

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(1)$**: Chỉ dùng hai biến đếm nguyên `ones` và `i`.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Cách trình bày ghi điểm trong phỏng vấn:**
   - Đầu tiên nêu cách duyệt xuôi `i += bits[i] + 1` (rất ngắn, chứng minh bạn hiểu đề).
   - Sau đó tối ưu tiếp: *"Vì bit `0` luôn đóng vai trò dấu ngắt ký tự, ta chỉ cần đếm số bit `1` liền kề từ cuối ngược lại đến bit `0` gần nhất — trung bình chỉ tốn $\mathcal{O}(1)$ thay vì luôn quét hết mảng."*
