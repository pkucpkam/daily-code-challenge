# 📚 Giải thích Chi tiết Bài 707 - Design Linked List

**Mục tiêu:** Tự cài đặt cấu trúc dữ liệu danh sách liên kết `MyLinkedList` (0-indexed, không dùng `java.util.LinkedList`) hỗ trợ các thao tác: `get(index)`, `addAtHead(val)`, `addAtTail(val)`, `addAtIndex(index, val)`, và `deleteAtIndex(index)`.

---

## 🎯 Phân tích bài toán

### 1. Tại sao nên chọn Danh sách liên kết đôi (Doubly Linked List) với 2 nút giả (`head`, `tail`)?
- Nếu dùng danh sách liên kết đơn không có nút giả, mỗi lần thêm/xóa tại `index == 0` hoặc `index == size - 1` phải rẽ nhánh xử lý con trỏ `head`/`tail` rất dễ sai sót, và `addAtTail` mất $\mathcal{O}(N)$ nếu không giữ `tail`.
- Khi dùng **Doubly Linked List** có sẵn hai nút giả (sentinel nodes) `head` và `tail` luôn nối với nhau (`head.next = tail`, `tail.prev = head`):
  1. Mọi nút thật đều nằm giữa hai nút khác (không bao giờ có `null` ở `prev` hay `next` của nút thật) $\implies$ **loại bỏ hoàn toàn mọi trường hợp biên null** khi chèn và xóa!
  2. `addAtHead` và `addAtTail` chạy trong **$\mathcal{O}(1)$ tuyệt đối** thông qua hàm dùng chung `insertBetween(left, right, val)`.
  3. Khi tìm nút tại `index`, ta có thể so sánh `index < size / 2` để chọn đi xuôi từ `head.next` hay đi ngược từ `tail.prev`, giúp giảm một nửa quãng đường duyệt!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Danh sách liên kết đơn (Singly Linked List) | Cách 2: Danh sách liên kết đôi + Sentinel (`head`, `tail`) ⭐ |
| :--- | :--- | :--- |
| **`addAtHead`** | $\mathcal{O}(1)$ | **$\mathcal{O}(1)$** |
| **`addAtTail`** | $\mathcal{O}(N)$ (hoặc $\mathcal{O}(1)$ nếu lưu `tail`) | **$\mathcal{O}(1)$** |
| **`get`, `addAtIndex`, `deleteAtIndex`** | $\mathcal{O}(\text{index})$ | **$\mathcal{O}(\min(\text{index}, N - \text{index}))$** |
| **Độ sạch mã nguồn** | Phải xử lý riêng trường hợp rỗng / đầu / cuối | **Thống nhất bằng `insertBetween`, cực kỳ sạch sẽ** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Bất biến cấu trúc:** Tại mọi thời điểm, chuỗi `head -> n_0 -> n_1 -> ... -> n_{size-1} -> tail` là một danh sách liên kết đôi đối xứng hai chiều (`x.next.prev == x` và `x.prev.next == x` với mọi nút liên tiếp) và `size` bằng đúng số nút thật nằm giữa `head` và `tail`.
2. **Kiểm chứng `getNode(index)` với $0 \le \text{index} < \text{size}$:**
   - Nếu $\text{index} < \text{size} / 2$: bắt đầu từ $n_0 = \text{head.next}$ và tiến đúng `index` bước $\implies$ dừng tại $n_{\text{index}}$.
   - Ngược lại: bắt đầu từ $n_{\text{size}-1} = \text{tail.prev}$ và lùi đúng $(\text{size} - 1 - \text{index})$ bước $\implies$ dừng tại $n_{\text{index}}$.
3. **Kiểm chứng chèn và xóa:**
   - `addAtIndex(index, val)`: nếu `index > size` thì bỏ qua; nếu `index <= 0` thì chèn sau `head`; nếu `index == size` thì chèn trước `tail`; nếu $0 < \text{index} < \text{size}$ thì chèn ngay trước nút $n_{\text{index}}$ thông qua `insertBetween(target.prev, target, val)` — nút mới chiếm đúng vị trí `index`.
   - `deleteAtIndex(index)`: với $0 \le \text{index} < \text{size}$, nối thẳng `target.prev` với `target.next` và giảm `size` đi 1, bảo toàn tính đối xứng hai chiều. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Doubly Linked List Có Nút Giả

### 💡 Thuật toán chi tiết
1. Tạo 2 nút giả `head` và `tail`, nối `head.next = tail`, `tail.prev = head`, `size = 0`.
2. Viết helper `getNode(index)` tìm nút thứ `index` theo chiều gần hơn (`head.next` hoặc `tail.prev`).
3. Viết helper `insertBetween(left, right, val)` tạo nút mới chèn giữa `left` và `right` và tăng `size++`.
4. Các thao tác `get`, `addAtHead`, `addAtTail`, `addAtIndex`, `deleteAtIndex` đều tái sử dụng hai helper trên.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với chuỗi lệnh ví dụ:
1. Khởi tạo: `head <-> tail` (`size = 0`).
2. `addAtHead(1)`: chèn giữa `head` và `tail` $\implies$ `head <-> [1] <-> tail` (`size = 1`).
3. `addAtTail(3)`: chèn giữa `[1]` và `tail` $\implies$ `head <-> [1] <-> [3] <-> tail` (`size = 2`).
4. `addAtIndex(1, 2)`: nút tại index 1 là `[3]`, chèn giữa `[1]` và `[3]` $\implies$ `head <-> [1] <-> [2] <-> [3] <-> tail` (`size = 3`).
5. `get(1)` $\implies$ trả về **`2`**.
6. `deleteAtIndex(1)`: gỡ `[2]` $\implies$ `head <-> [1] <-> [3] <-> tail` (`size = 2`).
7. `get(1)` $\implies$ trả về **`3`**.

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
class MyLinkedList {
    private static class Node {
        int val;
        Node prev;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    private final Node head; // Nút giả đầu danh sách
    private final Node tail; // Nút giả cuối danh sách
    private int size;

    public MyLinkedList() {
        head = new Node(0);
        tail = new Node(0);
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    // Tìm nút tại vị trí index (0 <= index < size), chọn hướng duyệt ngắn hơn
    private Node getNode(int index) {
        Node curr;
        if (index < size / 2) {
            curr = head.next;
            for (int i = 0; i < index; i++) {
                curr = curr.next;
            }
        } else {
            curr = tail.prev;
            for (int i = size - 1; i > index; i--) {
                curr = curr.prev;
            }
        }
        return curr;
    }

    private void insertBetween(Node left, Node right, int val) {
        Node node = new Node(val);
        node.prev = left;
        node.next = right;
        left.next = node;
        right.prev = node;
        size++;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }
        return getNode(index).val;
    }

    public void addAtHead(int val) {
        insertBetween(head, head.next, val);
    }

    public void addAtTail(int val) {
        insertBetween(tail.prev, tail, val);
    }

    public void addAtIndex(int index, int val) {
        if (index > size) {
            return;
        }
        if (index <= 0) {
            addAtHead(val);
            return;
        }
        if (index == size) {
            addAtTail(val);
            return;
        }

        Node target = getNode(index);
        insertBetween(target.prev, target, val);
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) {
            return;
        }

        Node target = getNode(index);
        target.prev.next = target.next;
        target.next.prev = target.prev;
        size--;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`head.next = tail; tail.prev = head;`**:
   - Hai nút giả đóng vai trò biên cố định giúp danh sách không bao giờ thực sự rỗng về mặt con trỏ.
2. **`if (index < size / 2) ... else ...`**:
   - Tối ưu tìm kiếm hai đầu của Doubly Linked List: chỉ duyệt tối đa $\lfloor N / 2 \rfloor$ bước.
3. **`insertBetween(Node left, Node right, int val)`**:
   - Gom logic gắn 4 liên kết (`node.prev`, `node.next`, `left.next`, `right.prev`) và `size++` vào một hàm duy nhất, tránh lặp code ở `addAtHead`, `addAtTail`, và `addAtIndex`.
4. **`if (index == size) { addAtTail(val); return; }`**:
   - Khi `index == size`, không thể gọi `getNode(index)` vì chỉ số hợp lệ của nút hiện có chỉ từ `0` đến `size - 1`; ta xử lý riêng bằng `addAtTail(val)` trong $\mathcal{O}(1)$.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **`addAtHead`, `addAtTail`:** $\mathcal{O}(1)$.
- **`get`, `addAtIndex`, `deleteAtIndex`:** $\mathcal{O}(\min(\text{index}, N - \text{index}))$ (tệ nhất $\mathcal{O}(N)$).

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(N)$**, với $N$ là số phần tử hiện có trong danh sách liên kết.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Sentinel Nodes là vũ khí bí mật của Linked List:**
   - Trong phỏng vấn, việc dùng `head` và `tail` giả chứng tỏ bạn biết cách thiết kế cấu trúc dữ liệu sạch sẽ, giảm thiểu bug con trỏ `null` khi thao tác đầu/cuối danh sách.
2. **Kiểm tra kỹ biên `index == size` và `index > size`:**
   - Đề bài quy định `addAtIndex(size, val)` thêm vào cuối danh sách, còn `addAtIndex(> size, val)` thì không làm gì; trong khi `get(size)` và `deleteAtIndex(size)` đều không hợp lệ.
