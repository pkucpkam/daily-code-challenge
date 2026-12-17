# 📚 Giải thích Chi tiết Bài 735 - Asteroid Collision

**Mục tiêu:** Cho mảng số nguyên `asteroids` biểu diễn các thiên thạch xếp thẳng hàng. Giá trị tuyệt đối là kích thước, dấu biểu thị hướng di chuyển (`> 0` sang phải, `< 0` sang trái) với cùng vận tốc. Khi hai thiên thạch gặp nhau, viên nhỏ hơn nổ (nếu bằng nhau thì cả hai cùng nổ). Hãy trả về trạng thái các thiên thạch còn lại sau mọi va chạm.

---

## 🎯 Phân tích bài toán

### 1. Khi nào hai thiên thạch mới thực sự va chạm?
Xét thiên thạch đứng bên trái là $A$ và đứng bên phải là $B$. Có 4 cặp hướng có thể xảy ra:
- $(+, +)$: cả hai đi sang phải $\implies$ **không bao giờ gặp nhau**.
- $(-, -)$: cả hai đi sang trái $\implies$ **không bao giờ gặp nhau**.
- $(-, +)$: $A$ đi sang trái, $B$ đi sang phải $\implies$ đi xa nhau dần $\implies$ **không bao giờ gặp nhau**.
- **$(+, -)$**: $A$ đi sang phải (`> 0`), $B$ đi sang trái (`< 0`) $\implies$ **CHỈ trường hợp này mới xảy ra va chạm!**

### 2. Mô phỏng bằng Ngăn xếp (Stack Simulation)
- Duyệt từng thiên thạch `ast` từ trái sang phải, dùng một ngăn xếp `stack` lưu các thiên thạch đang sống sót ở bên trái.
- Nếu `ast > 0` (đi sang phải): không thể đụng bất kỳ thiên thạch nào ở bên trái nó $\implies$ đẩy thẳng vào `stack`.
- Nếu `ast < 0` (đi sang trái): nó có thể liên tiếp va chạm ngược về bên trái với các thiên thạch đang ở đỉnh `stack` miễn là `stack[top - 1] > 0`:
  - Nếu `stack[top - 1] < -ast`: đỉnh stack nhỏ hơn $\implies$ nổ (`top--`), `ast` tiếp tục sống để đụng phần tử tiếp theo bên dưới.
  - Nếu `stack[top - 1] == -ast`: kích thước bằng nhau $\implies$ cả hai cùng nổ (`top--`, `alive = false`).
  - Nếu `stack[top - 1] > -ast`: đỉnh stack lớn hơn $\implies$ `ast` nổ (`alive = false`).
- Nếu sau vòng `while` mà `alive` vẫn là `true` (hoặc `stack` rỗng, hoặc đỉnh `stack < 0`), đẩy `ast` vào `stack`.

### 3. Tối ưu cài đặt bằng mảng nguyên thủy `int[]` thay cho `Deque<Integer>`
- Vì kích thước ngăn xếp không bao giờ vượt quá `asteroids.length`, ta dùng mảng `int[] stack = new int[asteroids.length]` với con trỏ `top = 0`:
  - Tránh hoàn toàn chi phí boxing/unboxing `Integer`.
  - Kết thúc chỉ cần trả về `Arrays.copyOf(stack, top)`.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: `Deque<Integer>` (`ArrayDeque`) | Cách 2: Mảng nguyên thủy đóng vai trò Stack ⭐ |
| :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(N)$ | **$\mathcal{O}(N)$** (hằng số nhỏ nhất, không boxing) |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(N)$ | **$\mathcal{O}(N)$** |
| **Đánh giá** | Dễ đọc nhưng tốn thêm bước chép từ `Deque` sang `int[]` | **Nhanh nhất trên LeetCode, code gọn và trực tiếp** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Bất biến của Stack:** Trước khi xét `asteroids[i]`, mảng `stack[0 .. top - 1]` chứa trạng thái ổn định (không còn cặp nào va chạm nhau) của tiền tố `asteroids[0 .. i - 1]`. Đặc biệt, tất cả phần tử `< 0` trong stack (nếu có) đều nằm hoàn toàn bên trái mọi phần tử `> 0` — tức stack có dạng `[-, -, ..., -, +, +, ..., +]`.
2. **Duy trì bất biến khi thêm `ast = asteroids[i]`:**
   - Nếu `ast > 0`: đứng ở tận cùng bên phải và đi sang phải nên không gặp bất kỳ phần tử nào trong `stack`, thêm vào cuối giữ nguyên dạng `[-...-, +...+]`.
   - Nếu `ast < 0`: nó chỉ có thể đụng các phần tử `> 0` ở phần đuôi của `stack` theo đúng thứ tự từ phải sang trái (vì hai phần tử kề nhau phải chạm nhau trước khi `ast` đi qua được). Vòng lặp `while` mô phỏng chính xác từng va chạm cho tới khi hoặc `ast` nổ (`alive == false`), hoặc toàn bộ phần tử `> 0` bị phá hủy (đỉnh stack trở thành `< 0` hoặc `top == 0`, khi đó đặt `ast` vào vẫn giữ nguyên dạng `[-...-, +...+]`). $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Stack Trên Mảng Nguyên Thủy

### 💡 Thuật toán chi tiết
1. Tạo `int[] stack = new int[asteroids.length]` và `int top = 0`.
2. Với mỗi `ast` trong `asteroids`:
   - Khởi tạo `alive = true`.
   - Lặp `while (alive && ast < 0 && top > 0 && stack[top - 1] > 0)`:
     - Nếu `stack[top - 1] < -ast`: `top--`.
     - Ngược lại nếu `stack[top - 1] == -ast`: `top--`, `alive = false`.
     - Ngược lại: `alive = false`.
   - Nếu `alive`: gán `stack[top++] = ast`.
3. Trả về `Arrays.copyOf(stack, top)`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `asteroids = [3, 5, -6, 2, -1, 4]`:

| `ast` | Va chạm với đỉnh `stack` | Hành động | `stack[0..top-1]` sau bước |
| :---: | :--- | :--- | :--- |
| `3` | Không (`top == 0`) | Push `3` | `[3]` |
| `5` | Không (`5 > 0`) | Push `5` | `[3, 5]` |
| `-6` | Đụng `5` (`5 < 6` $\to$ nổ `5`); đụng `3` (`3 < 6` $\to$ nổ `3`) | Pop `5`, Pop `3`, Push `-6` | `[-6]` |
| `2` | Không (`2 > 0`) | Push `2` | `[-6, 2]` |
| `-1` | Đụng `2` (`2 > 1` $\to$ `-1` nổ) | `alive = false` | `[-6, 2]` |
| `4` | Không (`4 > 0`) | Push `4` | **`[-6, 2, 4]`** ✅ |

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
import java.util.Arrays;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int[] stack = new int[asteroids.length];
        int top = 0;

        for (int ast : asteroids) {
            boolean alive = true;

            // Va chạm chỉ xảy ra khi phần tử đỉnh stack đi sang phải (> 0) và ast đi sang trái (< 0)
            while (alive && ast < 0 && top > 0 && stack[top - 1] > 0) {
                if (stack[top - 1] < -ast) {
                    // Thiên thạch trên stack nhỏ hơn -> bị phá hủy, ast tiếp tục xét với phần tử trước đó
                    top--;
                } else if (stack[top - 1] == -ast) {
                    // Hai thiên thạch bằng nhau -> cả hai cùng nổ
                    top--;
                    alive = false;
                } else {
                    // Thiên thạch trên stack lớn hơn -> ast bị phá hủy
                    alive = false;
                }
            }

            if (alive) {
                stack[top++] = ast;
            }
        }

        return Arrays.copyOf(stack, top);
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`while (alive && ast < 0 && top > 0 && stack[top - 1] > 0)`**:
   - Điều kiện tối giản nhưng bao quát trọn vẹn quy luật vật lý: chỉ va chạm khi `ast` đi trái (`< 0`) gặp đỉnh `stack` đi phải (`> 0`) và `ast` chưa bị phá hủy.
2. **`if (stack[top - 1] < -ast) top--;`**:
   - So sánh kích thước hai viên thiên thạch ngược dấu: vì `stack[top - 1] > 0` và `ast < 0`, `-ast` chính là `Math.abs(ast)`.
3. **`return Arrays.copyOf(stack, top);`**:
   - Cắt đúng `top` phần tử còn sống sót từ đầu mảng `stack` làm kết quả trả về.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(N)$**:
  - Mỗi thiên thạch được đẩy vào `stack` tối đa 1 lần và lấy ra (`top--`) tối đa 1 lần trong suốt quá trình chạy (Amortized $\mathcal{O}(1)$ cho mỗi phần tử).

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(N)$**:
  - Mảng `stack` kích thước $N \le 10^4$.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Cẩn thận bẫy hướng di chuyển `[-5, 10]`:**
   - Rất nhiều người viết nhầm điều kiện va chạm thành `stack[top - 1] * ast < 0` (trái dấu), điều đó sẽ cho `[-5, 10]` va chạm nhau dù chúng đang đi ngược ra xa nhau! Phải là `stack[top - 1] > 0 && ast < 0`.
2. **Mở rộng:**
   - **LeetCode 2751 - Robot Collisions:** cùng mô hình Stack `R` vs `L`, nhưng các robot có vị trí bất kỳ nên cần sắp xếp theo vị trí trước khi chạy stack.
