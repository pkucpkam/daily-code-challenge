# 📚 Giải thích Chi tiết Bài 731 - My Calendar II

**Mục tiêu:** Thiết kế lớp `MyCalendarTwo` cho phép đặt các khoảng nửa mở `[startTime, endTime)` sao cho tại mọi thời điểm có tối đa **2 sự kiện** trùng nhau (tức không bao giờ xảy ra **triple booking** — 3 sự kiện cùng giao tại một điểm).

---

## 🎯 Phân tích bài toán

### 1. Phân tách bài toán thành 2 danh sách: `bookings` và `overlaps`
- Gọi `bookings` là danh sách tất cả các sự kiện đã đặt thành công.
- Gọi `overlaps` là danh sách các khoảng thời gian hiện đang bị **đặt chồng 2 lần (double-booked)**.
- Khi có yêu cầu đặt khoảng mới $[s, e)$:
  1. **Kiểm tra Triple Booking:** Khoảng mới gây ra triple booking khi và chỉ khi nó giao với ít nhất một khoảng nằm trong `overlaps`!
     $$\max(o_{\text{start}}, s) < \min(o_{\text{end}}, e) \implies \text{trả về } \texttt{false}$$
  2. **Cập nhật vùng giao đôi mới:** Nếu không đụng bất kỳ khoảng nào trong `overlaps`, chắc chắn khoảng mới hoàn toàn hợp lệ. Ta duyệt `bookings` để tìm tất cả phần giao mới $[\max(b_{\text{start}}, s),\ \min(b_{\text{end}}, e))$ thêm vào `overlaps`, rồi thêm $[s, e)$ vào `bookings` và trả về `true`.

### 2. Tại sao không cần ghép các khoảng trong `overlaps`?
- Khi ta chuẩn bị thêm $[s, e)$ (đã qua bước 1, tức $[s, e)$ không giao với bất kỳ khoảng nào trong `overlaps`), mọi phần giao mới tạo bởi $[s, e)$ với các sự kiện trong `bookings` đều **rời nhau với mọi khoảng cũ trong `overlaps`** và **cũng rời nhau đôi một** (vì nếu hai phần giao mới trùng nhau tại một điểm $t$, tại $t$ đã có 2 sự kiện cũ $\implies t$ phải nằm trong `overlaps`, mâu thuẫn với bước 1!).
- Do đó, số lượng phần tử trong `overlaps` luôn nhỏ hơn số phần tử trong `bookings` (tối đa $\le N - 1$ đoạn rời nhau)!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Hai danh sách (`bookings` + `overlaps`) ⭐ | Cách 2: Sweep Line / Difference Array (`TreeMap`) |
| :--- | :--- | :--- |
| **Thời gian mỗi lệnh `book`** | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ (quét các mốc + $\mathcal{O}(\log N)$ chèn `TreeMap`) |
| **Tổng thời gian cho $N$ lệnh** | **$\mathcal{O}(N^2)$** ($N \le 1000$, hằng số cực nhỏ) | $\mathcal{O}(N^2)$ (hằng số lớn hơn do duyệt cây đỏ-đen và rollback) |
| **Khả năng tổng quát cho $k$-booking** | Chỉ chuyên cho $k = 3$ (hoặc phức tạp khi $k$ lớn) | **Tổng quát tức thì cho mọi $k$-booking (`active >= k`)** |
| **Đánh giá** | **Nhanh nhất, gọn nhất cho My Calendar II** | Rất tốt cho follow-up tổng quát |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Bất biến:** Sau mỗi thao tác thành công:
   - Không có thời điểm $t$ nào thuộc về $\ge 3$ khoảng trong `bookings`.
   - Tập hợp các khoảng trong `overlaps` phủ chính xác tập hợp mọi thời điểm $t$ thuộc về đúng $2$ khoảng trong `bookings`.
2. **Kiểm chứng bước `book(s, e)`:**
   - Nếu tồn tại $t \in [s, e)$ đã thuộc về $2$ khoảng trong `bookings`, theo bất biến $t$ nằm trong một khoảng của `overlaps`, nên vòng lặp 1 chắc chắn phát hiện $\max(o_0, s) < \min(o_1, e)$ và trả về `false` mà không sửa `bookings` hay `overlaps`.
   - Ngược lại, mọi $t \in [s, e)$ trước đó thuộc về $0$ hoặc $1$ khoảng trong `bookings`. Với những điểm $t$ thuộc về đúng $1$ khoảng $b \in \text{bookings}$, sau khi thêm $[s, e)$, $t$ sẽ thuộc về $2$ khoảng và được phủ chính xác bởi khoảng giao $[\max(b_0, s), \min(b_1, e))$ thêm vào `overlaps` ở vòng lặp 2. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Theo Dõi `bookings` và `overlaps`

### 💡 Thuật toán chi tiết
1. Duy trì 2 danh sách `List<int[]> bookings` và `List<int[]> overlaps`.
2. Trong `book(startTime, endTime)`:
   - Duyệt từng khoảng `overlap` trong `overlaps`: nếu `Math.max(overlap[0], startTime) < Math.min(overlap[1], endTime)`, trả về `false`.
   - Duyệt từng khoảng `booking` trong `bookings`: tính `os = Math.max(booking[0], startTime)`, `oe = Math.min(booking[1], endTime)`; nếu `os < oe`, thêm `{os, oe}` vào `overlaps`.
   - Thêm `{startTime, endTime}` vào `bookings` và trả về `true`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với chuỗi lệnh ví dụ:
1. `book(10, 20)` $\to$ `bookings=[[10,20]]`, `overlaps=[]` $\implies$ `true`.
2. `book(50, 60)` $\to$ `bookings=[[10,20], [50,60]]`, `overlaps=[]` $\implies$ `true`.
3. `book(10, 40)` $\to$ giao `[10,20)` $\implies$ `overlaps=[[10,20]]`, `bookings` thêm `[10,40]` $\implies$ `true`.
4. `book(5, 15)` $\to$ giao `overlaps[0]=[10,20)` tại `[10,15)` $\implies$ **`false`**!
5. `book(5, 10)` $\to$ `max(5,10) = 10` không `< min(10,20) = 10` $\implies$ không giao! Thêm `[5,10]` vào `bookings` $\implies$ `true`.
6. `book(25, 55)` $\to$ không giao `[10,20)`; giao `[50,60)` tại `[50,55)` và `[10,40)` tại `[25,40)` $\implies$ `overlaps` thêm `[50,55], [25,40]`, `bookings` thêm `[25,55]` $\implies$ **`true`** ✅.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

### Cách 1: Hai danh sách `bookings` và `overlaps` ⭐ (Khuyên dùng)

```java
import java.util.ArrayList;
import java.util.List;

class MyCalendarTwo {
    // Danh sách tất cả các sự kiện đã đặt thành công
    private final List<int[]> bookings;
    // Danh sách các khoảng thời gian đã bị đặt chồng 2 lần (double-booked)
    private final List<int[]> overlaps;

    public MyCalendarTwo() {
        this.bookings = new ArrayList<>();
        this.overlaps = new ArrayList<>();
    }

    public boolean book(int startTime, int endTime) {
        // 1. Nếu khoảng mới giao với bất kỳ vùng đã chồng 2 lần nào -> gây chồng 3 lần (triple booking)
        for (int[] overlap : overlaps) {
            if (Math.max(overlap[0], startTime) < Math.min(overlap[1], endTime)) {
                return false;
            }
        }

        // 2. Hợp lệ -> ghi nhận các đoạn giao mới phát sinh với những sự kiện cũ vào overlaps
        for (int[] booking : bookings) {
            int overlapStart = Math.max(booking[0], startTime);
            int overlapEnd = Math.min(booking[1], endTime);
            if (overlapStart < overlapEnd) {
                overlaps.add(new int[]{overlapStart, overlapEnd});
            }
        }

        bookings.add(new int[]{startTime, endTime});
        return true;
    }
}
```

---

### Cách 2 (Tham khảo): Sweep Line với `TreeMap` (Dễ mở rộng cho $k$-booking)

```java
import java.util.TreeMap;

class MyCalendarTwoSweepLine {
    private final TreeMap<Integer, Integer> delta = new TreeMap<>();

    public boolean book(int startTime, int endTime) {
        delta.put(startTime, delta.getOrDefault(startTime, 0) + 1);
        delta.put(endTime, delta.getOrDefault(endTime, 0) - 1);

        int active = 0;
        for (int d : delta.values()) {
            active += d;
            if (active >= 3) {
                // Hoàn tác thay đổi trước khi trả về false
                delta.put(startTime, delta.get(startTime) - 1);
                if (delta.get(startTime) == 0) delta.remove(startTime);
                delta.put(endTime, delta.get(endTime) + 1);
                if (delta.get(endTime) == 0) delta.remove(endTime);
                return false;
            }
        }

        return true;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`if (Math.max(overlap[0], startTime) < Math.min(overlap[1], endTime)) return false;`**:
   - Hai khoảng nửa mở `[a, b)` và `[c, d)` giao nhau khi và chỉ khi `max(a, c) < min(b, d)`. Kiểm tra toàn bộ `overlaps` trước khi chỉnh sửa bất kỳ danh sách nào giúp không cần logic rollback.
2. **`if (overlapStart < overlapEnd) overlaps.add(new int[]{overlapStart, overlapEnd});`**:
   - Với mọi sự kiện cũ `booking` có phần giao với sự kiện mới, phần giao `[overlapStart, overlapEnd)` từ nay có đúng 2 sự kiện chồng lên nên được đưa vào `overlaps`.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(N)$** cho mỗi lần gọi `book` ($N$ là số sự kiện đã đặt thành công).
- **Tổng thời gian cho $Q \le 1000$ lệnh:** $\mathcal{O}(Q^2) \le 10^6$ phép toán cơ bản, chạy cực nhanh.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(Q)$**: `bookings` có tối đa $Q$ phần tử và `overlaps` có tối đa $Q - 1$ phần tử (vì các khoảng double-booked rời nhau đôi một).

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Tận dụng công thức giao 2 đoạn chuẩn:**
   - Thay vì viết 4 trường hợp rẽ nhánh phức tạp, `Math.max(s1, s2) < Math.min(e1, e2)` vừa kiểm tra giao nhau vừa tính luôn chính xác đoạn giao `[maxStart, minEnd)` trong 2 dòng.
2. **Sẵn sàng cho Follow-up "Nếu là $k$-booking bất kỳ thì sao?":**
   - Hãy trình bày Cách 1 vì tốc độ và độ ngắn gọn, sau đó chủ động nói thêm Cách 2 (Sweep Line với `TreeMap`) chỉ cần đổi điều kiện `if (active >= k)` là tổng quát hóa được cho mọi $k$.
