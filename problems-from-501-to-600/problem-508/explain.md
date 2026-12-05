# 📚 Giải thích Chi tiết Bài 714 - Best Time to Buy and Sell Stock with Transaction Fee

**Mục tiêu:** Cho mảng giá cổ phiếu `prices` theo từng ngày và phí giao dịch `fee` cho mỗi cặp mua–bán hoàn tất. Có thể giao dịch không giới hạn số lần (nhưng tại một thời điểm chỉ được giữ tối đa 1 cổ phiếu). Hãy tìm **lợi nhuận tối đa** có thể đạt được.

---

## 🎯 Phân tích bài toán

### 1. Mô hình hóa bằng Máy trạng thái (State Machine DP)
Tại cuối mỗi ngày $i$, ta chỉ có thể ở một trong **2 trạng thái**:
1. **`cash`**: Không nắm giữ cổ phiếu nào.
   - Hoặc giữ nguyên trạng thái không giữ cổ phiếu từ hôm qua (`cash`).
   - Hoặc bán cổ phiếu đang giữ từ hôm qua ở mức giá `prices[i]` và trả phí giao dịch `fee` (`hold + prices[i] - fee`).
   $$\text{nextCash} = \max(\text{cash},\ \text{hold} + \text{prices}[i] - \text{fee})$$
2. **`hold`**: Đang nắm giữ đúng 1 cổ phiếu.
   - Hoặc tiếp tục giữ cổ phiếu từ hôm qua (`hold`).
   - Hoặc dùng tiền mặt từ hôm qua mua vào cổ phiếu ngày hôm nay (`cash - prices[i]`).
   $$\text{nextHold} = \max(\text{hold},\ \text{cash} - \text{prices}[i])$$

### 2. Khởi tạo ngày đầu tiên (`i = 0`)
- Nếu không mua ngày 0: `cash = 0`.
- Nếu mua ngày 0: `hold = -prices[0]`.
- Kết thúc ngày cuối cùng, trạng thái không giữ cổ phiếu (`cash`) chắc chắn lớn hơn hoặc bằng trạng thái ôm cổ phiếu (`hold`), nên đáp án là `cash`.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: DP mảng 2 trạng thái `dp[n][2]` | Cách 2: State Machine DP tối ưu 2 biến (`cash`, `hold`) ⭐ |
| :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(N)$ | **$\mathcal{O}(1)$** |
| **Đánh giá** | Dễ đọc nhưng tốn mảng `n x 2` | **Gọn nhẹ, chuẩn mực cho toàn bộ chuỗi bài Stock** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

Ta chứng minh bằng quy nạp rằng sau vòng lặp tại ngày $i$:
- `cash` là lợi nhuận lớn nhất có thể sau khi xử lý các ngày $0 \dots i$ và kết thúc với $0$ cổ phiếu trong tay.
- `hold` là lợi nhuận lớn nhất có thể sau khi xử lý các ngày $0 \dots i$ và kết thúc với $1$ cổ phiếu trong tay.

1. **Ngày $i = 0$:** Kết thúc ngày 0 không giữ cổ phiếu thì không thể bán, lợi nhuận tối đa là `0`; giữ 1 cổ phiếu bắt buộc phải mua tại ngày 0, lợi nhuận là `-prices[0]`.
2. **Bước quy nạp ($i \ge 1$):**
   - Để kết thúc ngày $i$ với $0$ cổ phiếu: hoặc cuối ngày $i-1$ có $0$ cổ phiếu và không làm gì (lợi nhuận `cash`), hoặc cuối ngày $i-1$ có $1$ cổ phiếu và bán ở ngày $i$ (lợi nhuận `hold + prices[i] - fee`). Lấy $\max$ cho kết quả tối ưu.
   - Để kết thúc ngày $i$ với $1$ cổ phiếu: hoặc cuối ngày $i-1$ có $1$ cổ phiếu và giữ tiếp (`hold`), hoặc cuối ngày $i-1$ có $0$ cổ phiếu và mua ở ngày $i$ (`cash - prices[i]`). Lấy $\max$ cho kết quả tối ưu.
3. Kết thúc ngày $N-1$, luôn tồn tại phương án tối ưu không nắm giữ cổ phiếu (nếu còn cổ phiếu ở ngày cuối mà không bán thì bỏ qua giao dịch mua trước đó sẽ không bị lỗ), do đó `cash` chính là lợi nhuận tối đa toàn cục. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Quy Hoạch Động 2 Biến Trạng Thái

### 💡 Thuật toán chi tiết
1. Khởi tạo `cash = 0`, `hold = -prices[0]`.
2. Duyệt `i` từ `1` đến `prices.length - 1`:
   - `nextCash = Math.max(cash, hold + prices[i] - fee)`
   - `nextHold = Math.max(hold, cash - prices[i])`
   - Cập nhật `cash = nextCash`, `hold = nextHold`.
3. Trả về `cash`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `prices = [1, 3, 2, 8, 4, 9], fee = 2`:

| Ngày `i` | `prices[i]` | `cash` mới (`max(cash, hold + price - 2)`) | `hold` mới (`max(hold, cash - price)`) | Diễn giải |
| :---: | :---: | :---: | :---: | :--- |
| `0` | `1` | `0` | `-1` | Mua tại giá `1` |
| `1` | `3` | `max(0, -1 + 3 - 2) = 0` | `max(-1, 0 - 3) = -1` | Giữ cổ phiếu giá `1` |
| `2` | `2` | `max(0, -1 + 2 - 2) = 0` | `max(-1, 0 - 2) = -1` | Tiếp tục giữ |
| `3` | `8` | `max(0, -1 + 8 - 2) = 5` | `max(-1, 0 - 8) = -1` | Bán tại `8`, lãi `5` |
| `4` | `4` | `max(5, -1 + 4 - 2) = 5` | `max(-1, 5 - 4) = 1` | Mua lại tại `4`, còn dư `1` |
| `5` | `9` | `max(5, 1 + 9 - 2) = 8` | `max(1, 5 - 9) = 1` | Bán tại `9`, tổng lãi **`8`** ✅ |

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
class Solution {
    public int maxProfit(int[] prices, int fee) {
        // cash: lợi nhuận tối đa khi KHÔNG giữ cổ phiếu vào cuối ngày
        // hold: lợi nhuận tối đa khi ĐANG giữ 1 cổ phiếu vào cuối ngày
        int cash = 0;
        int hold = -prices[0];

        for (int i = 1; i < prices.length; i++) {
            int nextCash = Math.max(cash, hold + prices[i] - fee);
            int nextHold = Math.max(hold, cash - prices[i]);
            cash = nextCash;
            hold = nextHold;
        }

        return cash;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`int cash = 0; int hold = -prices[0];`**:
   - Khởi tạo trực tiếp từ ngày 0, nhờ đó không cần xử lý riêng mảng `prices.length == 1` (vòng lặp không chạy và trả về `0`).
2. **`int nextCash = Math.max(cash, hold + prices[i] - fee);`**:
   - Tính phí giao dịch `fee` một lần duy nhất tại thời điểm bán (hoặc có thể tính lúc mua `- prices[i] - fee`, kết quả hoàn toàn tương đương!).
3. **`int nextHold = Math.max(hold, cash - prices[i]);`**:
   - Lưu qua biến `nextCash` / `nextHold` giúp đảm bảo cả hai trạng thái ngày $i$ đều chuyển đổi từ trạng thái cuối ngày $i - 1$.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(N)$**: Với $N = \text{prices.length} \le 5 \times 10^4$, duyệt mảng đúng 1 lần.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(1)$**: Chỉ dùng các biến nguyên đơn giản.

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Khung tư duy chung cho tất cả các bài Stock trên LeetCode:**
   - **121 (1 lần):** giới hạn `k = 1`.
   - **122 (vô hạn lần, không phí):** chính là bài 714 với `fee = 0`.
   - **309 (có cooldown 1 ngày):** thêm biến trạng thái `sold` hoặc dùng `prevCash` từ `i - 2`.
   - **714 (có phí giao dịch):** trừ `fee` khi bán (hoặc khi mua).
   - Cùng một mẫu State Machine DP giải quyết được tất cả!
