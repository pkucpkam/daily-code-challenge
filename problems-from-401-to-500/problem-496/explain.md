# 📚 Giải thích Chi tiết Bài 697 - Degree of an Array

**Mục tiêu:** Cho mảng số nguyên không âm `nums`. **Bậc (degree)** của mảng là tần suất xuất hiện lớn nhất của một phần tử bất kỳ trong mảng. Hãy tìm độ dài nhỏ nhất của một **mảng con liên tiếp (contiguous subarray)** có cùng bậc với `nums`.

---

## 🎯 Phân tích bài toán

### 1. Điều kiện để một mảng con có cùng bậc với mảng gốc
Giả sử mảng gốc `nums` có bậc là $D$.
- Để một mảng con liên tiếp $S$ cũng có bậc là $D$, phải tồn tại ít nhất một giá trị $x$ có tần suất bằng $D$ trong `nums` và **toàn bộ** $D$ lần xuất hiện của $x$ đều nằm gọn bên trong $S$.
- Mảng con ngắn nhất chứa toàn bộ $D$ lần xuất hiện của giá trị $x$ chính là đoạn bắt đầu từ vị trí xuất hiện đầu tiên $\text{first}[x]$ và kết thúc tại vị trí xuất hiện cuối cùng $\text{last}[x]$:
  $$\text{length}(x) = \text{last}[x] - \text{first}[x] + 1$$
- Như vậy, nếu có nhiều phần tử cùng đạt tần suất lớn nhất $D$, đáp án sẽ là:
  $$\min_{\text{freq}[x] = D} (\text{last}[x] - \text{first}[x] + 1)$$

### 2. Gộp thành 1 lần duyệt duy nhất (One-Pass)
Thay vì duyệt 1 lượt để tìm `first`, `last`, `count` rồi duyệt thêm 1 lượt nữa qua bảng băm:
- Khi ta đang duyệt tại chỉ số `i` và thấy phần tử `val = nums[i]` đạt tần suất `freq`:
  - Tại thời điểm đó, `i` chính là vị trí xuất hiện cuối cùng tính đến hiện tại của `val`.
  - Nếu `freq > degree`: tìm được kỷ lục bậc mới, lập tức gán `degree = freq` và `minLength = i - firstIndex.get(val) + 1`.
  - Nếu `freq == degree`: `val` cũng đạt bậc tối đa hiện tại, cập nhật `minLength = Math.min(minLength, i - firstIndex.get(val) + 1)`.
- Kết thúc vòng lặp, `degree` chắc chắn bằng đúng bậc toàn cục của mảng và `minLength` là độ dài ngắn nhất tương ứng!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: 3 HashMap (2-Pass) | Cách 2: HashMap One-Pass ⭐ | Cách 3: Mảng trực tiếp (`0..49999`) |
| :--- | :--- | :--- | :--- |
| **Số lần duyệt** | 2 lần (duyệt mảng + duyệt map) | **1 lần duy nhất** | 1 lần duy nhất |
| **Độ phức tạp Thời gian** | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ (hằng số nhỏ nhất) |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(N)$ | $\mathcal{O}(U)$ ($U \le N$ phần tử phân biệt) | $\mathcal{O}(M)$ ($M = 50000$) |
| **Đánh giá** | Dễ đọc nhưng dài dòng | **Tổng quát (không phụ thuộc miền giá trị), sạch đẹp** | Rất nhanh trên LeetCode nhưng phụ thuộc giới hạn $0 \le \text{nums}[i] < 50000$ |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. Gọi $D$ là bậc thực sự của mảng `nums`. Với mỗi phần tử $x$ đạt tần suất $D$, mọi mảng con chứa đủ $D$ lần xuất hiện của $x$ đều có độ dài $\ge \text{last}[x] - \text{first}[x] + 1$, và chính đoạn $[\text{first}[x], \text{last}[x]]$ có bậc là $D$ (vì không phần tử nào xuất hiện quá $D$ lần trong mảng gốc nên cũng không thể quá $D$ lần trong mảng con).
2. Trong quá trình duyệt từ $i = 0$ đến $N - 1$, tần suất `freq` của mỗi giá trị tăng dần mỗi lần gặp lại nó.
3. Với mỗi giá trị $x$ có tổng số lần xuất hiện bằng $D$, tại lần xuất hiện cuối cùng $i = \text{last}[x]$, `freq` đạt đúng $D$:
   - Nếu đây là phần tử đầu tiên đạt mức $D$, biến `degree` đang nhỏ hơn $D$, nên nhánh `if (freq > degree)` kích hoạt, reset `degree = D` và đặt `minLength = last[x] - first[x] + 1`.
   - Với mọi phần tử $y$ khác đạt mức $D$ ở chỉ số $j = \text{last}[y] > i$, biến `degree` lúc này đã bằng $D$, nên nhánh `else if (freq == degree)` kích hoạt và lấy $\min$ với `last[y] - first[y] + 1`.
4. Sau chỉ số cuối cùng đạt $D$, không phần tử nào có `freq >= D` nữa, do đó `minLength` giữ nguyên giá trị nhỏ nhất trên tập tất cả các phần tử có bậc $D$. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): HashMap Một Lần Duyệt (One-Pass)

### 💡 Thuật toán chi tiết
1. Tạo 2 `HashMap<Integer, Integer>`:
   - `count`: lưu số lần xuất hiện tính đến hiện tại của mỗi giá trị.
   - `firstIndex`: lưu chỉ số xuất hiện đầu tiên của mỗi giá trị.
2. Khởi tạo `degree = 0`, `minLength = 0`.
3. Duyệt `i` từ `0` đến `nums.length - 1`:
   - Ghi nhận vị trí đầu tiên nếu chưa có: `firstIndex.putIfAbsent(nums[i], i)`.
   - Tăng tần suất `freq = count.getOrDefault(nums[i], 0) + 1`, cập nhật `count`.
   - Nếu `freq > degree`: cập nhật `degree = freq` và `minLength = i - firstIndex.get(nums[i]) + 1`.
   - Ngược lại nếu `freq == degree`: cập nhật `minLength = Math.min(minLength, i - firstIndex.get(nums[i]) + 1)`.
4. Trả về `minLength`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `nums = [1, 2, 2, 3, 1]`:

| `i` | `val` | `firstIndex[val]` | `freq` | `degree` trước | Hành động | `degree` sau | `minLength` |
| :---: | :---: | :---: | :---: | :---: | :--- | :---: | :---: |
| `0` | `1` | `0` | `1` | `0` | `freq > degree` $\implies$ `len = 0 - 0 + 1 = 1` | `1` | `1` |
| `1` | `2` | `1` | `1` | `1` | `freq == degree` $\implies$ `min(1, 1 - 1 + 1) = 1` | `1` | `1` |
| `2` | `2` | `1` | `2` | `1` | `freq > degree` $\implies$ `len = 2 - 1 + 1 = 2` | `2` | `2` |
| `3` | `3` | `3` | `1` | `2` | `freq < degree` $\implies$ bỏ qua | `2` | `2` |
| `4` | `1` | `0` | `2` | `2` | `freq == degree` $\implies$ `min(2, 4 - 0 + 1) = 2` | `2` | **`2`** |

Kết quả trả về: **`2`** (tương ứng mảng con `[2, 2]`).

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

### Cách 1: HashMap Một Lần Duyệt ⭐ (Khuyên dùng)

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> firstIndex = new HashMap<>();

        int degree = 0;
        int minLength = 0;

        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];
            firstIndex.putIfAbsent(val, i);

            int freq = count.getOrDefault(val, 0) + 1;
            count.put(val, freq);

            if (freq > degree) {
                // Tìm thấy bậc mới lớn hơn -> cập nhật ngay độ dài mảng con ngắn nhất
                degree = freq;
                minLength = i - firstIndex.get(val) + 1;
            } else if (freq == degree) {
                // Cùng đạt bậc tối đa -> chọn đoạn có độ dài nhỏ hơn
                minLength = Math.min(minLength, i - firstIndex.get(val) + 1);
            }
        }

        return minLength;
    }
}
```

---

### Cách 2 (Tham khảo): Tối ưu tốc độ bằng mảng tĩnh (tận dụng ràng buộc `0 <= nums[i] <= 49999`)

```java
class SolutionArray {
    public int findShortestSubArray(int[] nums) {
        int maxVal = 0;
        for (int x : nums) {
            if (x > maxVal) maxVal = x;
        }

        int[] count = new int[maxVal + 1];
        int[] first = new int[maxVal + 1];
        int degree = 0;
        int minLength = 0;

        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];
            if (count[val] == 0) {
                first[val] = i;
            }
            int freq = ++count[val];

            if (freq > degree) {
                degree = freq;
                minLength = i - first[val] + 1;
            } else if (freq == degree) {
                minLength = Math.min(minLength, i - first[val] + 1);
            }
        }

        return minLength;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`firstIndex.putIfAbsent(val, i);`**:
   - Chỉ lưu lại vị trí `i` nếu `val` chưa từng xuất hiện trước đó, đảm bảo luôn giữ được chỉ số xuất hiện đầu tiên.
2. **`int freq = count.getOrDefault(val, 0) + 1; count.put(val, freq);`**:
   - Tăng số lần xuất hiện của `val` thêm 1 và lưu lại vào bảng băm `count`.
3. **`if (freq > degree)`**:
   - Khi có một phần tử vượt qua kỷ lục tần suất `degree` cũ, toàn bộ độ dài cũ không còn là của bậc mới nữa $\implies$ ghi đè `minLength` bằng độ dài đoạn của `val`.
4. **`else if (freq == degree)`**:
   - Nếu `val` vừa san bằng kỷ lục `degree`, ta giữ đoạn ngắn hơn giữa `minLength` hiện tại và `i - firstIndex.get(val) + 1`.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(N)$**:
  - Với $N \le 50,000$. Vòng lặp duyệt mảng đúng 1 lần, các thao tác `HashMap` có độ phức tạp trung bình $\mathcal{O}(1)$.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(N)$** (chính xác là $\mathcal{O}(U)$ với $U \le N$ là số phần tử phân biệt trong `nums`):
  - Lưu trữ tối đa $N$ khóa trong hai `HashMap` (`count` và `firstIndex`).

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Nhận diện đặc trưng đoạn bao phủ:**
   - Khi bài toán hỏi về "mảng con ngắn nhất giữ nguyên tính chất tần suất", hãy nghĩ ngay đến bộ ba thông tin cho mỗi giá trị: `(count, firstIndex, lastIndex)`.
2. **One-Pass giúp gọn code và giảm hằng số thời gian:**
   - Lưu ý khi `freq > degree` phải **ghi đè** `minLength`, không phải lấy `Math.min`, vì các phần tử trước đó có tần suất nhỏ hơn `freq` không còn hợp lệ nữa!
3. **Thảo luận với người phỏng vấn:**
   - Nếu người phỏng vấn nhấn mạnh `0 <= nums[i] < 50000` và muốn tránh chi phí boxing `Integer` của `HashMap`, hãy đề xuất ngay Cách 2 dùng mảng nguyên thủy `int[]` (hoặc dùng `int[maxVal + 1]` như trên để không lãng phí bộ nhớ khi `maxVal` nhỏ).
