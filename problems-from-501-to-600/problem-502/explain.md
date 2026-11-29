# 📚 Giải thích Chi tiết Bài 705 - Design HashSet

**Mục tiêu:** Tự cài đặt cấu trúc dữ liệu `MyHashSet` mà **không sử dụng** các thư viện bảng băm có sẵn (`HashSet`, `HashMap`, ...), hỗ trợ 3 thao tác: `add(key)`, `remove(key)` và `contains(key)`.

---

## 🎯 Phân tích bài toán

### 1. Kiến trúc Bảng băm với Separate Chaining (Nối kết riêng biệt)
Mặc dù miền giá trị `0 <= key <= 10⁶` đủ nhỏ để dùng một mảng `boolean[1_000_001]`, trong phỏng vấn kỹ thuật (System/Data Structure Design), mục tiêu thực sự của bài toán là kiểm tra khả năng tự hiện thực **Hash Function + Collision Resolution**:
- Ta tạo một mảng `buckets` gồm $M$ ngăn (bucket), với $M$ là một **số nguyên tố** (ví dụ `10007`) để phân bố đều khóa khi lấy phần dư:
  $$h(\text{key}) = \text{key} \bmod M$$
- Mỗi bucket lưu đầu một **danh sách liên kết đơn (`Node`)** chứa các khóa có cùng mã băm (xử lý đụng độ - collision).
- Với tối đa $10^4$ lời gọi `add` và $M = 10007$, hệ số tải (load factor) tối đa $\alpha \le \frac{10000}{10007} < 1$, giúp mỗi bucket trung bình chỉ có $\le 1$ phần tử $\implies$ mọi thao tác đều đạt $\mathcal{O}(1)$ kỳ vọng!

### 2. Lưu ý khi thiết kế các thao tác
- **`add(key)`:** Phải duyệt chuỗi tại `buckets[idx]` kiểm tra xem `key` đã tồn tại chưa. Nếu đã có thì thoát ngay (vì Set không chứa phần tử trùng). Nếu chưa có thì chèn vào **đầu** danh sách liên kết (`buckets[idx] = new Node(key, buckets[idx])`) trong $\mathcal{O}(1)$.
- **`remove(key)`:** Duyệt giữ cặp con trỏ `prev` và `curr`. Khi tìm thấy `curr.key == key`, nối thẳng `prev.next = curr.next` (hoặc cập nhật `buckets[idx] = curr.next` nếu là nút đầu).
- **`contains(key)`:** Duyệt chuỗi tại `buckets[idx]`, trả về `true` ngay khi gặp `curr.key == key`, ngược lại trả về `false`.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Mảng `boolean[1000001]` | Cách 2: Separate Chaining với Linked List ⭐ |
| :--- | :--- | :--- |
| **Thời gian mỗi thao tác** | $\mathcal{O}(1)$ tuyệt đối | $\mathcal{O}(1)$ trung bình ($\mathcal{O}(N/M)$ tệ nhất) |
| **Bộ nhớ cấp phát** | Cố định $1\text{ MB}$ ngay cả khi chỉ lưu 5 số | Chỉ $\approx 40\text{ KB}$ cho mảng bucket + cấp phát theo số khóa thực tế |
| **Khả năng mở rộng miền giá trị** | Sụp đổ nếu `key` lên tới $10^9$ hoặc chuỗi `String` | **Dễ dàng mở rộng cho mọi miền số hoặc đối tượng bất kỳ** |
| **Đánh giá** | Mẹo ăn gian theo ràng buộc nhỏ | **Chuẩn phỏng vấn thiết kế Hash Table** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Vì hàm băm $h(\text{key}) = \text{key} \bmod 10007$ là ánh xạ tất định ($\text{key}_1 = \text{key}_2 \implies h(\text{key}_1) = h(\text{key}_2)$), mọi thao tác liên quan tới `key` đều truy cập đúng duy nhất bucket `buckets[hash(key)]`.
2. `add(key)` luôn quét hết danh sách tại `buckets[idx]` trước khi chèn vào đầu, nên không bao giờ tồn tại hai nút cùng `key` trong tập hợp.
3. Vì mỗi `key` xuất hiện tối đa 1 lần trong bucket tương ứng, `remove(key)` chỉ cần xóa đúng 1 nút khớp đầu tiên và dừng ngay, đảm bảo `contains(key)` sau đó trả về `false`. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Bảng Băm Separate Chaining

### 💡 Thuật toán chi tiết
1. Chọn `BUCKET_COUNT = 10007` (số nguyên tố lớn gần $10^4$).
2. Định nghĩa lớp nội tĩnh `Node(int key, Node next)` và mảng `Node[] buckets = new Node[BUCKET_COUNT]`.
3. Hàm `hash(key)` trả về `key % BUCKET_COUNT`.
4. `add(key)`: tìm trong `buckets[hash(key)]`; nếu chưa có thì chèn `new Node(key, buckets[idx])` làm đầu mới.
5. `remove(key)`: duyệt với `prev`, `curr` trong `buckets[hash(key)]`; nếu gặp `curr.key == key` thì gỡ nút khỏi danh sách.
6. `contains(key)`: duyệt `buckets[hash(key)]`; trả về `true` nếu có nút bằng `key`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Giả sử dùng bảng nhỏ $M = 5$ để minh họa:
- `add(1)`: $1 \bmod 5 = 1 \implies$ `buckets[1]: [1]`.
- `add(6)`: $6 \bmod 5 = 1$ (đụng độ tại bucket 1!) $\implies$ chèn đầu: `buckets[1]: [6] -> [1]`.
- `contains(1)`: kiểm tra bucket `1` $\implies$ đi qua `6` $\to$ gặp `1` $\implies$ `true`.
- `remove(6)`: kiểm tra bucket `1` $\implies$ gỡ nút đầu `6` $\implies$ `buckets[1]: [1]`.
- `contains(6)`: kiểm tra bucket `1` $\implies$ chỉ còn `1` $\implies$ `false`.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
class MyHashSet {
    private static final int BUCKET_COUNT = 10007;

    private static class Node {
        int key;
        Node next;

        Node(int key, Node next) {
            this.key = key;
            this.next = next;
        }
    }

    private final Node[] buckets;

    public MyHashSet() {
        this.buckets = new Node[BUCKET_COUNT];
    }

    private int hash(int key) {
        return key % BUCKET_COUNT;
    }

    public void add(int key) {
        int idx = hash(key);
        Node curr = buckets[idx];

        // Kiểm tra trùng lặp trước khi thêm để đảm bảo tính chất tập hợp
        while (curr != null) {
            if (curr.key == key) {
                return;
            }
            curr = curr.next;
        }

        // Chèn vào đầu danh sách liên kết của bucket trong O(1)
        buckets[idx] = new Node(key, buckets[idx]);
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

    public boolean contains(int key) {
        int idx = hash(key);
        Node curr = buckets[idx];

        while (curr != null) {
            if (curr.key == key) {
                return true;
            }
            curr = curr.next;
        }

        return false;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`private static final int BUCKET_COUNT = 10007;`**:
   - Dùng số nguyên tố giúp giảm tối đa khả năng các khóa có bội chung (như `10, 20, 30...` hoặc lũy thừa của 2) bị dồn cục vào cùng một bucket.
2. **`buckets[idx] = new Node(key, buckets[idx]);`**:
   - Kỹ thuật chèn đầu danh sách liên kết giúp thêm nút mới tức thì mà không cần giữ con trỏ `tail`.
3. **`if (prev == null) buckets[idx] = curr.next; else prev.next = curr.next;`**:
   - Phân biệt hai trường hợp khi xóa: xóa nút đầu của bucket (cần cập nhật trực tiếp `buckets[idx]`) và xóa nút nằm giữa/cuối.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **Trung bình $\mathcal{O}(1)$** cho cả 3 thao tác `add`, `remove`, `contains` (do load factor $\alpha \le 1$).
- **Trường hợp xấu nhất:** $\mathcal{O}(N)$ nếu toàn bộ $N$ khóa cố tình chia cùng số dư cho `10007` (có thể khắc phục trong hệ thống thực bằng rehashing hoặc chuyển chuỗi dài thành cây đỏ-đen như `HashMap` của Java 8+).

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(B + K)$**, với $B = 10007$ là số bucket và $K \le 10^4$ là số khóa hiện lưu trong tập hợp.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Chủ động hỏi phỏng vấn viên về giới hạn & yêu cầu thực tế:**
   - Nếu khóa có thể là số âm trong bài mở rộng, nhớ dùng `(key % B + B) % B` hoặc `Math.floorMod(key, B)`.
2. **Thảo luận về Rehashing:**
   - Khi thiết kế thực tế không biết trước số lượng lệnh gọi $Q$, ta nên theo dõi `size` và nhân đôi số bucket (rehash) khi `size / buckets.length > 0.75` — giống cơ chế `HashSet`/`HashMap` chuẩn của Java.
