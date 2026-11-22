# 📚 Giải thích Chi tiết Bài 696 - Count Binary Substrings

**Mục tiêu:** Cho một chuỗi nhị phân `s` chỉ gồm `'0'` và `'1'`. Hãy đếm số lượng chuỗi con không rỗng thỏa mãn hai điều kiện:
1. Số lượng chữ số `'0'` và `'1'` bằng nhau.
2. Tất cả các `'0'` đứng liên tiếp nhau và tất cả các `'1'` đứng liên tiếp nhau (tức là chuỗi con có dạng `00...011...1` hoặc `11...100...0`).

---

## 🎯 Phân tích bài toán

### 1. Nhóm các ký tự liên tiếp giống nhau (Group by Consecutive Characters)
Mỗi chuỗi nhị phân bất kỳ đều có thể biểu diễn thành một dãy độ dài của các nhóm ký tự giống nhau đứng xen kẽ.
- Ví dụ: `s = "00110011"` $\implies$ các nhóm có độ dài lần lượt là `[2, 2, 2, 2]`.
- Ví dụ: `s = "00011"` $\implies$ các nhóm có độ dài lần lượt là `[3, 2]`.

### 2. Tính số chuỗi con hợp lệ giữa hai nhóm kề nhau
Giả sử có hai nhóm ký tự kề nhau với độ dài là $a$ (ví dụ `a` số `'0'`) và $b$ (ví dụ `b` số `'1'`).
- Chuỗi con hợp lệ phải lấy $k$ ký tự cuối của nhóm thứ nhất và $k$ ký tự đầu của nhóm thứ hai ($1 \le k \le \min(a, b)$).
- Với mỗi giá trị $k$ từ $1$ đến $\min(a, b)$, ta thu được **duy nhất** 1 chuỗi con hợp lệ.
- Do đó, số lượng chuỗi con hợp lệ nằm giao giữa hai nhóm liên tiếp này chính xác là:
  $$\min(a, b)$$

- Vì một chuỗi con hợp lệ chỉ chứa tối đa 2 nhóm ký tự (`0...01...1` hoặc `1...10...0`), nó **không thể** trải dài qua nhóm thứ 3. Vì vậy, tổng kết quả chính là tổng $\min(\text{group}[i-1], \text{group}[i])$ trên tất cả các cặp nhóm kề nhau!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Lưu mảng độ dài các nhóm | Cách 2: Hai biến đếm trực tiếp (`prevGroup`, `currGroup`) ⭐ |
| :--- | :--- | :--- |
| **Cơ chế** | Tạo mảng `groups[]` lưu độ dài từng nhóm, sau đó cộng $\min(g[i-1], g[i])$ | Chỉ giữ độ dài nhóm trước (`prevGroup`) và nhóm đang đếm (`currGroup`) |
| **Độ phức tạp Thời gian** | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(N)$ | **$\mathcal{O}(1)$** |
| **Đánh giá** | Dễ hiểu, tốn thêm mảng phụ | **Tối ưu tuyệt đối cả thời gian lẫn không gian** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Mọi chuỗi con hợp lệ đều phải bắt đầu bằng một dãy gồm $k$ ký tự $c$ và kết thúc bằng một dãy gồm $k$ ký tự $\bar{c}$ (với $c \in \{0, 1\}, \bar{c} = 1 - c, k \ge 1$).
2. Do $c$ và $\bar{c}$ đứng liên tiếp nhau tại ranh giới chuyển đổi giữa 2 nhóm kề nhau $(G_{i-1}, G_i)$, mỗi chuỗi con hợp lệ tương ứng song ánh với một cặp $(i, k)$ sao cho $1 \le k \le \min(|G_{i-1}|, |G_i|)$.
3. Khi duyệt chuỗi từ trái sang phải:
   - Biến `currGroup` đếm chính xác độ dài nhóm hiện tại $|G_i|$.
   - Mỗi khi gặp ranh giới đổi ký tự (`s[i] != s[i - 1]`), ta cộng $\min(\text{prevGroup}, \text{currGroup})$ vào `count` (khi nhóm đầu tiên kết thúc thì `prevGroup = 0`, nên đóng góp $\min(0, |G_0|) = 0$), rồi gán `prevGroup = currGroup`, `currGroup = 1`.
   - Khi kết thúc vòng lặp, cặp nhóm cuối cùng chưa được cộng ở ranh giới sẽ được cộng thêm qua `count + Math.min(prevGroup, currGroup)`.
4. Do đó, mọi cặp nhóm kề nhau đều được tính đúng một lần. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Đếm Trực Tiếp Với 2 Biến O(1) Space

### 💡 Thuật toán chi tiết
1. Khởi tạo `prevGroup = 0`, `currGroup = 1`, `count = 0`.
2. Duyệt `i` từ `1` đến `s.length() - 1`:
   - Nếu `s.charAt(i) == s.charAt(i - 1)`: tăng `currGroup++`.
   - Ngược lại:
     - `count += Math.min(prevGroup, currGroup);`
     - `prevGroup = currGroup;`
     - `currGroup = 1;`
3. Sau vòng lặp, trả về `count + Math.min(prevGroup, currGroup)`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `s = "00110011"`:

| `i` | `s[i]` | So với `s[i-1]` | `prevGroup` | `currGroup` | Cộng thêm `min(prev, curr)` | `count` |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Khởi tạo | `'0'` | - | `0` | `1` | - | `0` |
| `1` | `'0'` | Giống | `0` | `2` | - | `0` |
| `2` | `'1'` | Khác | `2` | `1` | `min(0, 2) = 0` | `0` |
| `3` | `'1'` | Giống | `2` | `2` | - | `0` |
| `4` | `'0'` | Khác | `2` | `1` | `min(2, 2) = 2` (`"01"`, `"0011"`) | `2` |
| `5` | `'0'` | Giống | `2` | `2` | - | `2` |
| `6` | `'1'` | Khác | `2` | `1` | `min(2, 2) = 2` (`"10"`, `"1100"`) | `4` |
| `7` | `'1'` | Giống | `2` | `2` | - | `4` |
| Kết thúc | - | - | `2` | `2` | `min(2, 2) = 2` (`"01"`, `"0011"`) | **`6`** |

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

### Cách 1: Hai biến đếm trực tiếp $\mathcal{O}(1)$ Space ⭐ (Khuyên dùng)

```java
class Solution {
    public int countBinarySubstrings(String s) {
        int prevGroup = 0;
        int currGroup = 1;
        int count = 0;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                // Ký tự giống ký tự trước -> tiếp tục mở rộng nhóm hiện tại
                currGroup++;
            } else {
                // Đổi sang nhóm mới -> cộng số chuỗi con hợp lệ giữa 2 nhóm kề nhau
                count += Math.min(prevGroup, currGroup);
                prevGroup = currGroup;
                currGroup = 1;
            }
        }

        // Cộng nốt cặp nhóm cuối cùng sau khi kết thúc vòng lặp
        return count + Math.min(prevGroup, currGroup);
    }
}
```

---

### Cách 2 (Tham khảo): Lưu mảng độ dài từng nhóm $\mathcal{O}(N)$ Space

```java
class SolutionGroups {
    public int countBinarySubstrings(String s) {
        int[] groups = new int[s.length()];
        int idx = 0;
        groups[0] = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                groups[++idx] = 1;
            } else {
                groups[idx]++;
            }
        }

        int count = 0;
        for (int i = 1; i <= idx; i++) {
            count += Math.min(groups[i - 1], groups[i]);
        }
        return count;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`int prevGroup = 0, currGroup = 1;`**:
   - Ký tự đầu tiên `s[0]` tạo thành nhóm đầu tiên có độ dài tối thiểu là `1`; chưa có nhóm đứng trước nó nên `prevGroup = 0`.
2. **`if (s.charAt(i) == s.charAt(i - 1)) currGroup++;`**:
   - Nếu ký tự thứ `i` trùng với ký tự ngay trước đó, nó thuộc cùng một nhóm nên tăng kích thước `currGroup`.
3. **`else { count += Math.min(prevGroup, currGroup); prevGroup = currGroup; currGroup = 1; }`**:
   - Khi ký tự thay đổi, nhóm `currGroup` vừa kết thúc. Ta ghép nó với `prevGroup` để đếm $\min(\text{prevGroup}, \text{currGroup})$ chuỗi con hợp lệ, sau đó đẩy `currGroup` thành `prevGroup` cho cặp tiếp theo.
4. **`return count + Math.min(prevGroup, currGroup);`**:
   - Vòng lặp kết thúc khi vừa đếm xong nhóm cuối cùng nhưng chưa gặp lần đổi ký tự nào nữa, nên phải cộng thêm phần giao của cặp nhóm cuối cùng.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(N)$**:
  - Với $N$ là độ dài chuỗi `s` ($1 \le N \le 10^5$).
  - Chỉ duyệt qua chuỗi đúng 1 lần duy nhất (`one-pass`), mỗi ký tự thực hiện $\mathcal{O}(1)$ phép toán.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(1)$**:
  - Chỉ sử dụng 3 biến nguyên (`prevGroup`, `currGroup`, `count`) và biến lặp `i`, không dùng bất kỳ cấu trúc dữ liệu phụ nào.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Nhận diện mẫu Run-Length Encoding (RLE):**
   - Bất cứ khi nào bài toán yêu cầu xử lý các đoạn ký tự giống nhau liên tiếp (`consecutive identical characters`), hãy nghĩ ngay tới việc nén chuỗi thành độ dài các nhóm.
2. **Tối ưu không gian từ $\mathcal{O}(N)$ xuống $\mathcal{O}(1)$:**
   - Khi công thức chỉ phụ thuộc vào nhóm hiện tại và nhóm liền trước (`dp[i]` chỉ phụ thuộc `dp[i - 1]`), bạn luôn có thể loại bỏ mảng lưu trữ và thay bằng 2 biến trạng thái `prev` và `curr`.
3. **Đừng quên biên cuối vòng lặp:**
   - Rất nhiều ứng viên quên cộng `Math.min(prevGroup, currGroup)` sau khi thoát khỏi vòng `for`, làm thiếu mất cặp nhóm cuối cùng. Hãy luôn kiểm tra test case như `"01"` hoặc `"0011"` bằng tay để phát hiện lỗi này ngay lập tức.
