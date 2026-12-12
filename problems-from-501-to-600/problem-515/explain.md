# 📚 Giải thích Chi tiết Bài 725 - Split Linked List in Parts

**Mục tiêu:** Cho danh sách liên kết đơn `head` có $N$ nút và số nguyên $k$. Hãy chia danh sách thành $k$ đoạn liên tiếp sao cho độ dài chênh lệch giữa hai đoạn bất kỳ không quá 1, và các đoạn đứng trước có độ dài lớn hơn hoặc bằng các đoạn đứng sau (nếu thiếu nút thì các đoạn cuối là `null`).

---

## 🎯 Phân tích bài toán

### 1. Chia đều bằng phép chia lấy nguyên và phần dư
Với tổng độ dài $N$ và $k$ phần:
- Kích thước cơ sở của mỗi phần:
  $$\text{baseSize} = \left\lfloor \frac{N}{k} \right\rfloor$$
- Số phần dư:
  $$\text{extra} = N \bmod k$$
- Khi đó:
  - **`extra` phần đầu tiên** (`i = 0 .. extra - 1`) có kích thước `baseSize + 1`.
  - **`k - extra` phần còn lại** (`i = extra .. k - 1`) có kích thước `baseSize`.
- Kiểm tra tổng số nút:
  $$\text{extra} \cdot (\text{baseSize} + 1) + (k - \text{extra}) \cdot \text{baseSize} = k \cdot \text{baseSize} + \text{extra} = N$$
- Trường hợp $N < k$: $\text{baseSize} = 0$, $\text{extra} = N$, nên $N$ phần đầu tiên mỗi phần có `0 + 1 = 1` nút, còn `k - N` phần cuối tự động mang giá trị `null`!

### 2. Ngắt liên kết trực tiếp tại chỗ (In-Place Splitting)
- Ta không cần tạo nút mới (`new ListNode`): chỉ cần gán `parts[i] = curr`, tiến `partSize - 1` bước đến nút cuối của đoạn `i`, lưu `nextPart = curr.next`, đặt `curr.next = null` để cắt đuôi, rồi chuyển `curr = nextPart` cho đoạn tiếp theo.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Cắt trực tiếp tại chỗ (2-Pass) ⭐ | Cách 2: Chuyển sang mảng/tạo nút mới |
| :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(N + k)$ | $\mathcal{O}(N + k)$ |
| **Độ phức tạp Bộ nhớ phụ** | **$\mathcal{O}(1)$** (ngoài mảng kết quả cỡ $k$) | $\mathcal{O}(N)$ |
| **Đánh giá** | **Tiết kiệm bộ nhớ tối đa, chuẩn phỏng vấn Linked List** | Lãng phí bộ nhớ sao chép nút |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Gọi $s_i = \lfloor N / k \rfloor + [i < N \bmod k]$ với $0 \le i < k$.
   - Hiển nhiên $s_0 \ge s_1 \ge \dots \ge s_{k-1}$ và $s_0 - s_{k-1} \le 1$.
   - Tổng $\sum_{i=0}^{k-1} s_i = N$.
2. Khi `i < k` và `curr != null`, chắc chắn `partSize = s_i >= 1` (vì nếu `baseSize == 0` thì chỉ có `N` phần tử đầu có `i < N = extra`, tức `s_i == 1`; từ `i = N` trở đi thì `curr` đã thành `null` nên vòng lặp dừng sớm, để lại các phần tử còn lại của `parts` là `null`).
3. Do tổng số nút còn lại đúng bằng $\sum_{j=i}^{k-1} s_j \ge s_i$, lệnh nhảy `partSize - 1` bước luôn dừng ở một nút hợp lệ (`curr != null`), không bao giờ gây `NullPointerException`. Sau khi ngắt `curr.next = null`, đoạn `parts[i]` kết thúc chuẩn xác với đúng $s_i$ nút. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Đếm Độ Dài & Cắt Tại Chỗ

### 💡 Thuật toán chi tiết
1. Duyệt danh sách từ `head` để đếm tổng số nút `len`.
2. Tính `baseSize = len / k`, `extra = len % k`.
3. Khởi tạo `ListNode[] parts = new ListNode[k]` và con trỏ `curr = head`.
4. Lặp `i` từ `0` đến `k - 1` khi `curr != null`:
   - Gán `parts[i] = curr`.
   - Tính `partSize = baseSize + (i < extra ? 1 : 0)`.
   - Tiến `curr = curr.next` đúng `partSize - 1` lần.
   - Lưu `nextPart = curr.next`, gán `curr.next = null`, rồi `curr = nextPart`.
5. Trả về `parts`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `head = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]`, `k = 3`:
- `len = 10`, `baseSize = 10 / 3 = 3`, `extra = 10 % 3 = 1`.
- `i = 0` (`0 < 1`): `partSize = 4` $\implies$ lấy `1 -> 2 -> 3 -> 4`, ngắt sau `4`.
- `i = 1` (`1 >= 1`): `partSize = 3` $\implies$ lấy `5 -> 6 -> 7`, ngắt sau `7`.
- `i = 2` (`2 >= 1`): `partSize = 3` $\implies$ lấy `8 -> 9 -> 10`, ngắt sau `10`.
- Kết quả: `[[1,2,3,4], [5,6,7], [8,9,10]]`.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int len = 0;
        for (ListNode curr = head; curr != null; curr = curr.next) {
            len++;
        }

        int baseSize = len / k;
        int extra = len % k; // 'extra' phần đầu tiên sẽ có thêm 1 nút

        ListNode[] parts = new ListNode[k];
        ListNode curr = head;

        for (int i = 0; i < k && curr != null; i++) {
            parts[i] = curr;
            int partSize = baseSize + (i < extra ? 1 : 0);

            // Di chuyển tới nút cuối cùng của phần hiện tại
            for (int step = 1; step < partSize; step++) {
                curr = curr.next;
            }

            // Ngắt liên kết giữa phần hiện tại và phần tiếp theo
            ListNode nextPart = curr.next;
            curr.next = null;
            curr = nextPart;
        }

        return parts;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`for (int i = 0; i < k && curr != null; i++)`**:
   - Nếu `len < k` (hoặc `head == null`), khi `curr` chạm `null`, các phần tử còn lại trong mảng `parts` mặc định là `null` đúng yêu cầu đề bài.
2. **`for (int step = 1; step < partSize; step++) curr = curr.next;`**:
   - Xuất phát từ `step = 1` vì bản thân `curr` đang đứng ở nút thứ nhất của phần này rồi, chỉ cần bước thêm `partSize - 1` bước là tới nút cuối cùng của phần.
3. **`ListNode nextPart = curr.next; curr.next = null; curr = nextPart;`**:
   - Lưu con trỏ tới phần kế tiếp trước khi cắt `curr.next = null` để không làm mất phần đuôi danh sách.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(N + k)$**: Lượt 1 đi qua $N$ nút; lượt 2 đi qua $N$ nút và tối đa $k$ phần (dừng sớm nếu $N < k$).

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(k)$** cho mảng `ListNode[k]` trả về; bộ nhớ phụ ngoài output chỉ là **$\mathcal{O}(1)$**.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Luôn lưu `nextPart` trước khi cắt `curr.next = null`:**
   - Đây là thao tác kinh điển khi tách danh sách liên kết tại chỗ.
2. **Kiểm tra kỹ biên `head == null`:**
   - Khi `len = 0`, vòng `for` thứ hai thoát ngay vì `curr == null`, trả về mảng gồm toàn `null` kích thước `k` — hoàn toàn chính xác.
