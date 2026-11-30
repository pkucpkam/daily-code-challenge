# 📚 Giải thích Chi tiết Bài 706 - Design HashMap

**Mục tiêu:** Tự cài đặt cấu trúc bảng băm ánh xạ khóa–giá trị `MyHashMap` mà **không dùng** thư viện bảng băm có sẵn, hỗ trợ 3 thao tác: `put(key, value)`, `get(key)` và `remove(key)`.

---

## 🎯 Phân tích bài toán

### 1. Mở rộng từ `HashSet` sang `HashMap` bằng Separate Chaining
- Mỗi phần tử trong bucket không chỉ lưu `key` mà lưu cặp `(key, val)` trong một nút `Node(key, val, next)`.
- Dùng mảng `buckets` có kích thước nguyên tố `BUCKET_COUNT = 10007` với hàm băm:
  $$h(\text{key}) = \text{key} \bmod 10007$$
- Khi có tối đa $10^4$ lệnh `put`, hệ số tải $\alpha \le 1$, nên mỗi bucket trung bình chứa không quá 1 nút.

### 2. Hành vi chi tiết từng phương thức
- **`put(key, value)`:**
  - Duyệt danh sách liên kết tại `buckets[hash(key)]`.
  - Nếu gặp `curr.key == key`: **ghi đè** `curr.val = value` và thoát (không tạo nút trùng khóa).
  - Nếu không gặp: chèn `new Node(key, value, buckets[idx])` vào đầu bucket.
- **`get(key)`:**
  - Duyệt danh sách tại `buckets[hash(key)]`. Trả về `curr.val` nếu khớp, ngược lại trả về `-1`.
- **`remove(key)`:**
  - Duyệt bằng cặp `prev`, `curr`. Khi thấy `curr.key == key`, gỡ nút khỏi danh sách liên kết (cập nhật `buckets[idx]` nếu là nút đầu).

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Mảng `int[1000001]` điền `-1` | Cách 2: Separate Chaining với Linked List ⭐ |
| :--- | :--- | :--- |
| **Thời gian mỗi thao tác** | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ trung bình |
| **Bộ nhớ tiêu tốn** | Cố định $\approx 4\text{ MB}$ (kể cả khi map rỗng) | $\approx 40\text{ KB}$ mảng gốc + cấp phát đúng số cặp đã `put` |
| **Khả năng mở rộng** | Hạn chế vào miền khóa nhỏ | **Hoạt động tổng quát, chuẩn kiến trúc `java.util.HashMap`** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Mỗi khóa `key` luôn ánh xạ tới duy nhất chỉ số `idx = key % 10007`.
2. `put(key, value)` luôn kiểm tra toàn bộ danh sách tại `buckets[idx]` trước khi thêm mới; nếu `key` đã có thì cập nhật tại chỗ, do đó tại mọi thời điểm mỗi `key` có tối đa một bản ghi trong toàn bộ bảng băm.
3. Khi `key` tồn tại, `get(key)` trả về đúng giá trị lần `put` gần nhất; sau khi `remove(key)` gỡ bản ghi duy nhất đó ra khỏi `buckets[idx]`, `get(key)` chắc chắn trả về `-1`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Separate Chaining Với Danh Sách Liên Kết

### 💡 Thuật toán chi tiết
1. Khởi tạo `Node[] buckets = new Node[10007]`, mỗi `Node` lưu `(key, val, next)`.
2. `put(key, value)`: quét bucket `key % 10007`; nếu thấy `key` thì cập nhật `curr.val = value`, không thấy thì chèn đầu.
3. `get(key)`: quét bucket `key % 10007`; thấy thì trả về `curr.val`, hết danh sách trả về `-1`.
4. `remove(key)`: tìm và ngắt liên kết nút có `curr.key == key` trong bucket `key % 10007`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với ví dụ: `put(1, 1)`, `put(2, 2)`, `get(1)`, `get(3)`, `put(2, 1)`, `get(2)`, `remove(2)`, `get(2)`:
- `put(1, 1)` $\implies$ `buckets[1]: (1, 1)`
- `put(2, 2)` $\implies$ `buckets[2]: (2, 2)`
- `get(1)` $\implies$ `1`; `get(3)` $\implies$ `-1` (bucket `3` rỗng)
- `put(2, 1)` $\implies$ tìm thấy `key == 2` tại `buckets[2]`, cập nhật thành `(2, 1)`
- `get(2)` $\implies$ `1`
- `remove(2)` $\implies$ `buckets[2]` trở thành `null`
- `get(2)` $\implies$ `-1`

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
class MyHashMap {
    private static final int BUCKET_COUNT = 10007;

    private static class Node {
        int key;
        int val;
        Node next;

        Node(int key, int val, Node next) {
            this.key = key;
            this.val = val;
            this.next = next;
        }
    }

    private final Node[] buckets;

    public MyHashMap() {
        this.buckets = new Node[BUCKET_COUNT];
    }

    private int hash(int key) {
        return key % BUCKET_COUNT;
    }

    public void put(int key, int value) {
        int idx = hash(key);
        Node curr = buckets[idx];

        // Nếu khóa đã tồn tại -> cập nhật giá trị mới tại chỗ
        while (curr != null) {
            if (curr.key == key) {
                curr.val = value;
                return;
            }
            curr = curr.next;
        }

        // Khóa mới -> chèn cặp (key, value) vào đầu danh sách liên kết của bucket
        buckets[idx] = new Node(key, value, buckets[idx]);
    }

    public int get(int key) {
        int idx = hash(key);
        Node curr = buckets[idx];

        while (curr != null) {
            if (curr.key == key) {
                return curr.val;
            }
            curr = curr.next;
        }

        return -1;
    }

    public void remove(int key) {
        int idx = hash(key);
        Node curr = buckets[idx];
        Node prev = null;

        while (curr != null) {
            if (curr.key == key) {
                if (prev == null) {
                    buckets[idx] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`if (curr.key == key) { curr.val = value; return; }`**:
   - Đảm bảo ngữ nghĩa ghi đè (upsert) của `HashMap`: khóa trùng không tạo phần tử mới mà chỉ cập nhật `val`.
2. **`buckets[idx] = new Node(key, value, buckets[idx]);`**:
   - Chèn cặp mới vào đầu danh sách liên kết của bucket trong $\mathcal{O}(1)$.
3. **`return -1;` trong `get(key)`**:
   - Đáp ứng đúng đặc tả đề bài khi khóa không có trong map (lưu ý `value >= 0` theo ràng buộc nên `-1` không trùng với giá trị hợp lệ nào).

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **Trung bình $\mathcal{O}(1)$** cho `put`, `get`, `remove` (do $Q \le 10^4$ và $B = 10007$).
- **Xấu nhất:** $\mathcal{O}(N)$ nếu toàn bộ khóa rơi vào cùng một bucket.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(B + K)$**, với $B = 10007$ là số bucket và $K \le 10^4$ là số cặp `(key, value)` đang được lưu.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Cách tránh `if (prev == null)` khi xóa nút:**
   - Có thể dùng thêm nút giả (dummy head) cho mỗi bucket, nhưng giữ kiểm tra `prev == null` như trên giúp tiết kiệm không phải cấp phát $10007$ đối tượng `Node` rỗng khi khởi tạo `MyHashMap()`.
2. **Các phương án xử lý đụng độ khác:**
   - Ngoài *Separate Chaining* (dùng Linked List / Red-Black Tree), có thể nhắc tới *Open Addressing* (Linear Probing / Quadratic Probing / Double Hashing) khi muốn tối ưu cache locality trên mảng phẳng.
