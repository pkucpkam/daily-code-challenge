# 📚 Giải thích Chi tiết Bài 729 - My Calendar I

**Mục tiêu:** Thiết kế lớp `MyCalendar` hỗ trợ thao tác `book(startTime, endTime)` để đặt lịch cho khoảng nửa mở `[startTime, endTime)`. Trả về `true` và lưu sự kiện nếu nó không giao nhau với bất kỳ sự kiện nào đã đặt trước đó; ngược lại trả về `false` và không thêm vào lịch.

---

## 🎯 Phân tích bài toán

### 1. Điều kiện giao nhau của hai khoảng nửa mở
Hai khoảng nửa mở $[s_1, e_1)$ và $[s_2, e_2)$ giao nhau (tồn tại điểm chung) khi và chỉ khi:
$$\max(s_1, s_2) < \min(e_1, e_2) \iff s_1 < e_2 \ \text{và}\ s_2 < e_1$$
- Lưu ý: vì là khoảng nửa mở `[start, end)`, hai khoảng nối tiếp nhau như `[10, 20)` và `[20, 30)` **không** giao nhau (`20 < 20` là sai).

### 2. Vì sao dùng `TreeMap<Integer, Integer>` đạt $\mathcal{O}(\log N)$ mỗi truy vấn?
- Các sự kiện đã đặt thành công trong lịch luôn **rời nhau hoàn toàn**, nên chúng có một thứ tự toàn phần nghiêm ngặt theo thời điểm bắt đầu `start`:
  $$s_0 < e_0 \le s_1 < e_1 \le \dots$$
- Nếu lưu toàn bộ các khoảng vào `TreeMap<Integer, Integer>` (khóa là `start`, giá trị là `end`), khi muốn chèn khoảng mới `[startTime, endTime)`:
  - Ta **không cần** kiểm tra toàn bộ $N$ khoảng cũ!
  - Chỉ cần kiểm tra đúng **2 khoảng hàng xóm gần nhất** quanh `startTime`:
    1. **`prevStart = calendar.floorKey(startTime)`** (khoảng lớn nhất có `start <= startTime`):
       - Có xung đột khi và chỉ khi `calendar.get(prevStart) > startTime`.
    2. **`nextStart = calendar.ceilingKey(startTime)`** (khoảng nhỏ nhất có `start >= startTime`):
       - Có xung đột khi và chỉ khi `nextStart < endTime`.
- Nếu cả hai hàng xóm đều không xung đột $\implies$ khoảng mới nằm lọt hoàn toàn giữa `prevEnd` và `nextStart`, hoàn toàn hợp lệ $\implies$ thêm `calendar.put(startTime, endTime)` và trả về `true`!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Danh sách `List<int[]>` duyệt toàn bộ | Cách 2: `TreeMap` (`floorKey` / `ceilingKey`) ⭐ |
| :--- | :--- | :--- |
| **Thời gian mỗi lệnh `book`** | $\mathcal{O}(N)$ | **$\mathcal{O}(\log N)$** |
| **Tổng thời gian cho $N$ lệnh** | $\mathcal{O}(N^2)$ | **$\mathcal{O}(N \log N)$** |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ |
| **Đánh giá** | Đơn giản nhưng chậm nếu $N$ tăng lên $10^5$ | **Tối ưu $\mathcal{O}(\log N)$, tận dụng cây đỏ-đen cân bằng sẵn có** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Bất biến:** Mọi khoảng đã lưu trong `calendar` đều rời nhau từng cặp, tức nếu $s_a < s_b$ là hai khóa trong `calendar` thì $e_a \le s_b$. (Đặc biệt, mọi khóa trong `calendar` đều phân biệt).
2. Xét khoảng mới $[s, e)$ với $s < e$:
   - Gọi $s_{\text{prev}} = \text{floorKey}(s)$ (nếu tồn tại) là khóa lớn nhất $\le s$. Mọi khoảng có khóa $s' < s_{\text{prev}}$ đều có $e' \le s_{\text{prev}} \le s$, nên **không bao giờ** giao với $[s, e)$. Do đó, đối với tất cả các khoảng bắt đầu $\le s$, chỉ cần kiểm tra duy nhất $s_{\text{prev}}$ qua điều kiện $e_{\text{prev}} > s$. (Nếu $s_{\text{prev}} == s$, do $e_{\text{prev}} > s_{\text{prev}} = s$, điều kiện $e_{\text{prev}} > s$ lập tức phát hiện trùng và trả về `false`).
   - Gọi $s_{\text{next}} = \text{ceilingKey}(s)$ (nếu tồn tại) là khóa nhỏ nhất $\ge s$. Mọi khoảng có khóa $s'' > s_{\text{next}}$ đều có $s'' > s_{\text{next}}$. Nếu $s_{\text{next}} \ge e$, thì $s'' > s_{\text{next}} \ge e$, nên mọi khoảng sau đều bắt đầu $\ge e$ và **không thể** giao với $[s, e)$. Do đó chỉ cần kiểm tra duy nhất $s_{\text{next}} < e$.
3. Khi cả hai điều kiện đều an toàn, $[s, e)$ rời với tất cả khoảng đã lưu, giữ nguyên bất biến khi gọi `calendar.put(s, e)`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Cây Tìm Kiếm Cân Bằng (`TreeMap`)

### 💡 Thuật toán chi tiết
1. Khởi tạo `TreeMap<Integer, Integer> calendar = new TreeMap<>()`.
2. Trong `book(startTime, endTime)`:
   - Lấy `prevStart = calendar.floorKey(startTime)`. Nếu `prevStart != null && calendar.get(prevStart) > startTime`, trả về `false`.
   - Lấy `nextStart = calendar.ceilingKey(startTime)`. Nếu `nextStart != null && nextStart < endTime`, trả về `false`.
   - Gọi `calendar.put(startTime, endTime)` và trả về `true`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

1. `book(10, 20)`:
   - `prevStart = null`, `nextStart = null` $\implies$ lưu `(10 -> 20)`, trả về **`true`**.
2. `book(15, 25)`:
   - `prevStart = floorKey(15) = 10`. Vì `calendar.get(10) = 20 > 15` $\implies$ đụng độ! Trả về **`false`**.
3. `book(20, 30)`:
   - `prevStart = floorKey(20) = 10`. Kiểm tra `calendar.get(10) = 20 > 20` (sai, an toàn!).
   - `nextStart = ceilingKey(20) = null`.
   - Lưu `(20 -> 30)`, trả về **`true`** ✅.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
import java.util.TreeMap;

class MyCalendar {
    // Lưu các khoảng [start, end) đã đặt theo thứ tự tăng dần của start
    private final TreeMap<Integer, Integer> calendar;

    public MyCalendar() {
        this.calendar = new TreeMap<>();
    }

    public boolean book(int startTime, int endTime) {
        // Kiểm tra sự kiện gần nhất bắt đầu <= startTime
        Integer prevStart = calendar.floorKey(startTime);
        if (prevStart != null && calendar.get(prevStart) > startTime) {
            return false;
        }

        // Kiểm tra sự kiện gần nhất bắt đầu >= startTime
        Integer nextStart = calendar.ceilingKey(startTime);
        if (nextStart != null && nextStart < endTime) {
            return false;
        }

        calendar.put(startTime, endTime);
        return true;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`Integer prevStart = calendar.floorKey(startTime);`**:
   - Tìm sự kiện có thời điểm bắt đầu $\le \text{startTime}$ gần nhất trong $\mathcal{O}(\log N)$. Dùng `Integer` (object) để nhận diện trường hợp `null` khi không có sự kiện nào đứng trước.
2. **`calendar.get(prevStart) > startTime`**:
   - Lưu ý dấu `>` (không phải `>=`) vì khoảng là nửa mở `[prevStart, prevEnd)`: nếu `prevEnd == startTime` thì hai khoảng chỉ chạm mép, không trùng nhau.
3. **`Integer nextStart = calendar.ceilingKey(startTime);`** và **`nextStart < endTime`**:
   - Tương tự dùng dấu `<` (không phải `<=`) để cho phép `[startTime, endTime)` nối tiếp ngay trước `[nextStart, nextEnd)` khi `endTime == nextStart`.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(\log N)$** cho mỗi lời gọi `book` ($N$ là số sự kiện đã đặt).
- **Tổng thời gian cho $Q \le 1000$ lời gọi:** $\mathcal{O}(Q \log Q)$.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(Q)$**: Lưu tối đa $Q$ khoảng thời gian hợp lệ trong `TreeMap`.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Mở rộng chuỗi bài My Calendar:**
   - **My Calendar I (729):** Không cho phép 2 sự kiện trùng nhau $\implies$ `TreeMap` `floorKey`/`ceilingKey`.
   - **My Calendar II (731):** Không cho phép 3 sự kiện trùng nhau $\implies$ lưu danh sách sự kiện và danh sách vùng giao đôi (hoặc Sweep Line với `TreeMap` +1/-1).
   - **My Calendar III (732):** Tìm số sự kiện chồng chéo tối đa $\implies$ Sweep Line (Difference Array trên `TreeMap`).
