# 📚 Giải thích Chi tiết Bài 709 - To Lower Case

**Mục tiêu:** Cho một chuỗi `s` gồm các ký tự ASCII in được. Hãy chuyển mọi chữ cái viết hoa (`'A'`–`'Z'`) thành chữ cái viết thường tương ứng (`'a'`–`'z'`) và giữ nguyên các ký tự khác.

---

## 🎯 Phân tích bài toán

### 1. Quy luật bảng mã ASCII
Trong bảng mã ASCII chuẩn:
- Nhóm chữ cái hoa `'A'` đến `'Z'` có mã từ `65` (`0x41`) đến `90` (`0x5A`).
- Nhóm chữ cái thường `'a'` đến `'z'` có mã từ `97` (`0x61`) đến `122` (`0x7A`).
- Khoảng cách giữa một chữ hoa và chữ thường tương ứng luôn là:
  $$97 - 65 = 32 = 2^5$$
- Thậm chí ở cấp độ nhị phân, `'A'` (`0100 0001`) và `'a'` (`0110 0001`) chỉ khác nhau **duy nhất bit thứ 5** (`32 = 0x20`). Do đó `c + 32` và `c | 32` cho kết quả hoàn toàn giống nhau với mọi $c \in [\text{'A'}, \text{'Z'}]$.

### 2. Không phụ thuộc hàm dựng sẵn `String.toLowerCase()`
Trong phỏng vấn, mục đích của bài này là kiểm tra hiểu biết về bảng mã ASCII và thao tác chuỗi (`char[]` hoặc `StringBuilder`), chứ không phải gọi một dòng `s.toLowerCase()`.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: `char[]` + dịch ASCII (+32) ⭐ | Cách 2: `StringBuilder` | Cách 3: Gọi `s.toLowerCase()` |
| :--- | :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(N)$ (mảng `char[]` kích thước đúng $N$) | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ |
| **Đánh giá** | **Không cần mở rộng bộ đệm động, tối ưu và chuẩn phỏng vấn** | Tương tự nhưng nặng hơn nhẹ do object `StringBuilder` | Không thể hiện kỹ năng cài đặt |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Với mỗi ký tự $c = s[i]$:
   - Nếu `'A' <= c <= 'Z'`, ta có $c = \text{'A'} + k$ với $0 \le k \le 25$. Khi cộng thêm $32 = \text{'a'} - \text{'A'}$, giá trị mới là $\text{'a'} + k$, đúng là chữ thường tương ứng.
   - Nếu $c \notin [\text{'A'}, \text{'Z'}]$ (chữ thường, chữ số, dấu cách, ký tự đặc biệt), điều kiện `if` không thỏa mãn nên $c$ được giữ nguyên vẹn.
2. Sau khi duyệt hết $N$ ký tự, `new String(chars)` tạo đúng chuỗi kết quả. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Biến Đổi Tại Chỗ Trên Mảng `char[]`

### 💡 Thuật toán chi tiết
1. Chuyển chuỗi `s` thành mảng ký tự `char[] chars = s.toCharArray()`.
2. Duyệt từng phần tử `chars[i]`:
   - Nếu `chars[i] >= 'A' && chars[i] <= 'Z'`, gán `chars[i] = (char) (chars[i] + 32);`.
3. Trả về `new String(chars)`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `s = "Hello"`:
- `'H'` (72) $\in [65, 90] \implies 72 + 32 = 104$ (`'h'`)
- `'e'` (101) $\notin [65, 90] \implies$ giữ nguyên `'e'`
- `'l'` (108) $\notin [65, 90] \implies$ giữ nguyên `'l'`
- `'l'` (108) $\notin [65, 90] \implies$ giữ nguyên `'l'`
- `'o'` (111) $\notin [65, 90] \implies$ giữ nguyên `'o'`
$\implies$ Kết quả: **`"hello"`**.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
class Solution {
    public String toLowerCase(String s) {
        char[] chars = s.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            // Trong bảng mã ASCII, chữ hoa ('A'..'Z': 65..90) cách chữ thường ('a'..'z': 97..122) đúng 32
            if (chars[i] >= 'A' && chars[i] <= 'Z') {
                chars[i] = (char) (chars[i] + 32);
            }
        }

        return new String(chars);
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`char[] chars = s.toCharArray();`**:
   - Tạo mảng ký tự có thể thay đổi (mutable) từ chuỗi bất biến `String` của Java.
2. **`if (chars[i] >= 'A' && chars[i] <= 'Z')`**:
   - Chỉ biến đổi các chữ cái viết hoa tiếng Anh; các ký tự như chữ thường, số `'0'..'9'`, dấu câu được giữ nguyên.
3. **`chars[i] = (char) (chars[i] + 32);`**:
   - Ép kiểu về `char` sau phép cộng nguyên (có thể thay bằng `chars[i] |= 32;` hoặc `(char) (chars[i] - 'A' + 'a')`).

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(N)$**: Với $N = \text{s.length()} \le 100$, duyệt mảng đúng 1 lần.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(N)$**: Cần mảng `char[]` kích thước $N$ (trong Java, `String` là bất biến nên luôn cần $\mathcal{O}(N)$ để tạo chuỗi mới).

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Hiểu rõ `String` immutability trong Java:**
   - Tránh nối chuỗi bằng `res += ch` trong vòng lặp vì sẽ tạo $\mathcal{O}(N)$ đối tượng trung gian và tốn $\mathcal{O}(N^2)$ thời gian. Luôn dùng `char[]` (khi biết trước độ dài) hoặc `StringBuilder`.
2. **Thủ thuật bit:**
   - Biết rằng chữ hoa và chữ thường chỉ cách nhau bit `32` (`' '` — dấu cách!) là một kiến thức thú vị về thiết kế bảng mã ASCII.
