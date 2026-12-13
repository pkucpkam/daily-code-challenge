# 📚 Giải thích Chi tiết Bài 728 - Self Dividing Numbers

**Mục tiêu:** Cho hai số nguyên `left` và `right` ($1 \le \text{left} \le \text{right} \le 10^4$). Hãy trả về danh sách tất cả các số **tự chia (self-dividing numbers)** trong đoạn đóng `[left, right]` — tức là các số không chứa chữ số `0` và chia hết cho **mọi chữ số** cấu thành nên nó.

---

## 🎯 Phân tích bài toán

### 1. Kiểm tra từng chữ số bằng phép chia lấy dư (`% 10` và `/ 10`)
- Với một số nguyên dương `num`, thay vì chuyển sang `String` rồi duyệt ký tự (tạo rác bộ nhớ Heap cho từng số), ta dùng biến tạm `x = num` và tách lần lượt từng chữ số từ phải sang trái:
  - Chữ số cuối: `digit = x % 10`.
  - Nếu `digit == 0` hoặc `num % digit != 0` $\implies$ trả về `false` ngay lập tức (không thể chia cho `0`, và không chia hết cho `digit`).
  - Bỏ chữ số cuối: `x /= 10`.
- Nếu `x` giảm về `0` mà mọi chữ số đều hợp lệ $\implies$ trả về `true`.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Chuyển sang `String` (`String.valueOf`) | Cách 2: Tách chữ số bằng `% 10` và `/ 10` ⭐ |
| :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(D \cdot \log_{10} R)$ | $\mathcal{O}(D \cdot \log_{10} R)$ ($D = \text{right} - \text{left} + 1$) |
| **Bộ nhớ phụ (ngoài output)** | $\mathcal{O}(\log_{10} R)$ mỗi số (tạo $10^4$ chuỗi rác) | **$\mathcal{O}(1)$ tuyệt đối** |
| **Đánh giá** | Chậm hơn và tốn Garbage Collection | **Nhanh, sạch, không cấp phát chuỗi trung gian** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Vì `num >= 1`, ban đầu `x = num > 0`. Ở mỗi bước lặp `while (x > 0)`, `digit = x % 10` lấy đúng chữ số hàng đơn vị hiện tại của `x`, rồi `x /= 10` dịch phải 1 chữ số thập phân.
2. Do đó vòng lặp duyệt qua chính xác toàn bộ các chữ số thập phân của `num` từ hàng đơn vị tới chữ số cao nhất.
3. Điều kiện `digit == 0` được kiểm tra **trước** `num % digit != 0` (nhờ toán tử đoản mạch `||`), nên không bao giờ xảy ra lỗi chia cho `0` (`ArithmeticException`) và loại bỏ đúng các số chứa chữ số `0`.
4. Nếu mọi chữ số khác `0` và thỏa `num % digit == 0`, hàm trả về `true`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Tách Chữ Số Nguyên Học O(1) Extra Space

### 💡 Thuật toán chi tiết
1. Tạo `List<Integer> result = new ArrayList<>()`.
2. Duyệt `num` từ `left` đến `right`:
   - Gọi `isSelfDividing(num)`:
     - Gán `x = num`.
     - Trong khi `x > 0`: lấy `digit = x % 10`; nếu `digit == 0 || num % digit != 0` trả về `false`; gán `x /= 10`.
     - Trả về `true`.
   - Nếu `true`, thêm `num` vào `result`.
3. Trả về `result`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Kiểm tra nhanh vài số trong ví dụ `left = 47, right = 85`:
- `47`: `7` (`47 % 7 != 0`) $\implies$ `false`.
- `48`: `8` (`48 % 8 == 0`), `4` (`48 % 4 == 0`) $\implies$ **`true`** ✅.
- `50`: `0` (`digit == 0`) $\implies$ `false`.
- `55`: `5` (`55 % 5 == 0`), `5` (`55 % 5 == 0`) $\implies$ **`true`** ✅.
- Các số tìm được trong `[47, 85]`: `[48, 55, 66, 77]`.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> result = new ArrayList<>();

        for (int num = left; num <= right; num++) {
            if (isSelfDividing(num)) {
                result.add(num);
            }
        }

        return result;
    }

    private boolean isSelfDividing(int num) {
        int x = num;
        while (x > 0) {
            int digit = x % 10;
            // Không được chứa chữ số 0 và num phải chia hết cho từng chữ số của nó
            if (digit == 0 || num % digit != 0) {
                return false;
            }
            x /= 10;
        }
        return true;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`int x = num;`**:
   - Dùng biến bản sao `x` để tách chữ số, giữ nguyên giá trị gốc `num` phục vụ phép chia `num % digit`.
2. **`if (digit == 0 || num % digit != 0) return false;`**:
   - Thoát sớm (early return) ngay khi gặp chữ số `0` hoặc một chữ số không phải ước của `num`.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(D \cdot \log_{10} R)$**: Với $D = \text{right} - \text{left} + 1 \le 10^4$ và $R \le 10^4$, mỗi số có tối đa 5 chữ số $\implies$ tổng số phép toán $\le 5 \times 10^4$, chạy trong khoảng $1\text{ ms}$.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(1)$** bộ nhớ phụ (không tính danh sách kết quả `result` chứa tối đa $D$ phần tử).

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Ưu tiên thao tác số học `% 10`, `/ 10` thay vì ép kiểu sang `String`:**
   - Rất hay gặp trong các bài xử lý chữ số trên LeetCode (Palindrome Number, Reverse Integer, Happy Number, Add Digits).
2. **Thứ tự điều kiện `digit == 0 || num % digit != 0`:**
   - Luôn kiểm tra `digit == 0` bên trái phép `||` để tránh ngoại lệ chia cho `0`.
