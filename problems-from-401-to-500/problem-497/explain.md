# 📚 Giải thích Chi tiết Bài 698 - Partition to K Equal Sum Subsets

**Mục tiêu:** Cho mảng số nguyên dương `nums` ($N \le 16$) và số nguyên $k$. Hãy kiểm tra xem có thể chia mảng `nums` thành đúng $k$ tập hợp con khác rỗng sao cho tổng các phần tử trong mỗi tập hợp đều bằng nhau hay không.

---

## 🎯 Phân tích bài toán

### 1. Điều kiện cần (Necessary Conditions)
- Gọi $S = \sum_{i=0}^{N-1} \text{nums}[i]$.
- Để chia được thành $k$ tập có tổng bằng nhau, tổng $S$ bắt buộc phải chia hết cho $k$:
  $$S \bmod k = 0 \implies \text{target} = \frac{S}{k}$$
- Vì mọi phần tử đều nguyên dương ($\text{nums}[i] \ge 1$), nếu phần tử lớn nhất $\max(\text{nums}) > \text{target}$, chắc chắn không thể xếp phần tử đó vào bất kỳ tập nào $\implies$ trả về `false` ngay.

### 2. Tại sao cần Cắt tỉa nhánh (Pruning)?
Bài toán thuộc lớp **NP-Complete** (tương tự bài 473 - Matchsticks to Square, tổng quát cho $k$ tập hợp). Với $N \le 16$, nếu quay lui ngây thơ thử đặt mỗi phần tử vào 1 trong $k$ giỏ mà không cắt tỉa, số trạng thái lên tới $k^N$ (với $k=8, N=16$ là $8^{16} \approx 2.8 \times 10^{14}$ $\implies$ TLE chắc chắn).

Để thuật toán chạy trong vài mili-giây, ta áp dụng **4 kỹ thuật cắt tỉa cực mạnh**:
1. **Xây dựng lần lượt từng tập (Subset-by-Subset) theo thứ tự giảm dần:**
   - Sắp xếp `nums` tăng dần và duyệt ngược từ phần tử lớn nhất về nhỏ nhất (`i = startIdx` xuống `0`). Phần tử lớn nhanh chóng làm đầy `target` hoặc sớm vượt quá `target` để cắt nhánh ngay.
2. **Dừng sớm khi `k == 1`:**
   - Khi đã dựng thành công $k - 1$ tập hợp có tổng bằng `target`, toàn bộ các phần tử còn lại tự động có tổng bằng $S - (k - 1) \cdot \text{target} = \text{target}$ mà không cần kiểm tra thêm.
3. **Bỏ qua phần tử trùng giá trị ở cùng một bước chọn:**
   - Nếu `nums[i] == nums[i + 1]` và `nums[i + 1]` vừa bị từ chối ở cùng tầng đệ quy (`!used[i + 1]`), việc chọn `nums[i]` chắc chắn dẫn đến cây tìm kiếm giống hệt $\implies$ bỏ qua ngay.
4. **Cắt nhánh chết khi `currSum == 0`:**
   - Khi bắt đầu một tập hợp mới (`currSum == 0`), phần tử `nums[i]` đầu tiên chưa dùng mà ta thử chọn bắt buộc phải thuộc về một tập hợp nào đó trong đáp án (nếu tồn tại). Nếu chọn nó làm phần tử khởi đầu mà không thể ghép thành bộ $k$ tập hợp hợp lệ, thì dù đặt nó vào bất kỳ tập nào khác cũng thất bại $\implies$ `return false` ngay lập tức!

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Quay lui từng giỏ (Bucket DFS) | Cách 2: Quay lui từng tập + Cắt tỉa mạnh ⭐ | Cách 3: Bitmask DP (`O(N * 2^N)`) |
| :--- | :--- | :--- | :--- |
| **Ý tưởng** | Xét từng số, thử bỏ vào 1 trong $k$ giỏ | Lấp đầy từng tập đến `target`, rồi chuyển sang tập kế | `dp[mask]` lưu tổng dư mod `target` của tập con `mask` |
| **Độ phức tạp Thời gian** | $\mathcal{O}(k^N)$ (có cắt tỉa trùng giỏ) | Tệ nhất $\mathcal{O}(k \cdot 2^N)$, thực tế cực nhanh nhờ 4 tầng cắt tỉa | $\mathcal{O}(N \cdot 2^N)$ ($16 \times 65536 \approx 10^6$) |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ | $\mathcal{O}(2^N)$ |
| **Đánh giá** | Dễ TLE nếu thiếu cắt tỉa giỏ đối xứng | **Gọn, tiết kiệm bộ nhớ $\mathcal{O}(N)$, chạy $0-2\text{ ms}$** | Đảm bảo $\mathcal{O}(N \cdot 2^N)$ chặt nhưng tốn mảng $2^{16}$ |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Điều kiện dừng `k == 1`:** Do $S = k \cdot \text{target}$ và $k - 1$ tập hợp rời nhau đầu tiên đều có tổng bằng $\text{target}$, tập hợp phần tử còn lại có tổng đúng bằng $S - (k-1)\cdot \text{target} = \text{target}$. Vì $\text{target} \ge \max(\text{nums}) \ge 1$, tập hợp cuối cùng chắc chắn khác rỗng.
2. **Thứ tự chỉ số `startIdx` trong cùng một tập hợp:** Trong một tập hợp, thứ tự chọn phần tử không ảnh hưởng đến tổng. Ép chỉ số giảm dần (`i` từ `startIdx` về `0`) giúp mỗi tập con chỉ được xét đúng một hoán vị chuẩn tắc (chỉ số giảm dần), loại bỏ trùng lặp tổ hợp trong cùng một tập.
3. **Cắt tỉa khi `currSum == 0`:** Vì tất cả $k$ tập hợp có vai trò bình đẳng (chỉ cần tổng đều bằng `target`), phần tử chưa dùng đầu tiên `nums[i]` ở trạng thái `currSum == 0` *bắt buộc* phải nằm trong một tập nào đó. Nếu không tồn tại cách chọn các phần tử còn lại để hoàn thành tập chứa `nums[i]` cùng $k-1$ tập còn lại, thì toàn bộ bài toán vô nghiệm.
4. **Cắt tỉa trùng giá trị:** Nếu `i < startIdx` và `nums[i] == nums[i + 1]` với `used[i + 1] == false`, tức là tại chính trạng thái `currSum` hiện tại ta vừa thử nhánh lấy phần tử có giá trị bằng `nums[i]` (tại vị trí `i + 1`) và đã thất bại. Thay `nums[i + 1]` bằng `nums[i]` không làm thay đổi tập đa trị (multiset) các phần tử còn lại $\implies$ chắc chắn cũng thất bại. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Backtracking Từng Tập Kết Hợp Cắt Tỉa

### 💡 Thuật toán chi tiết
1. Tính tổng `totalSum` của `nums`. Nếu `totalSum % k != 0`, trả về `false`.
2. Tính `target = totalSum / k`. Sắp xếp `nums` tăng dần. Nếu `nums[n - 1] > target`, trả về `false`.
3. Tạo mảng `boolean[] used = new boolean[n]` và gọi `backtrack(nums, k, target, 0, n - 1, used)`:
   - Nếu `k == 1`: trả về `true`.
   - Nếu `currSum == target`: gọi đệ quy xây dựng tập tiếp theo `backtrack(nums, k - 1, target, 0, n - 1, used)`.
   - Duyệt `i` từ `startIdx` xuống `0`:
     - Bỏ qua nếu `used[i]` hoặc `currSum + nums[i] > target`.
     - Bỏ qua nếu `i < startIdx && nums[i] == nums[i + 1] && !used[i + 1]`.
     - Đánh dấu `used[i] = true`, đệ quy với `(currSum + nums[i], i - 1)`. Nếu trả về `true` $\implies$ trả về `true`.
     - Hoàn tác `used[i] = false`.
     - Nếu `currSum == 0`: trả về `false` ngay.
   - Trả về `false`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `nums = [4, 3, 2, 3, 5, 2, 1], k = 4`:
- `totalSum = 20`, `target = 20 / 4 = 5`.
- Sau khi sắp xếp tăng dần: `nums = [1, 2, 2, 3, 3, 4, 5]`.

Quá trình ghép từng tập từ lớn đến nhỏ:
1. **Tập 1 (`k = 4`, `currSum = 0`):**
   - Chọn `5` (`idx = 6`) $\implies$ `currSum = 5 == target` $\implies$ xong tập `(5)`!
2. **Tập 2 (`k = 3`, `currSum = 0`):**
   - Chọn `4` (`idx = 5`) $\implies$ `currSum = 4`.
   - Thử `3` (`4+3 > 5`), `2` (`4+2 > 5`), chọn `1` (`idx = 0`) $\implies$ `currSum = 5 == target` $\implies$ xong tập `(4, 1)`!
3. **Tập 3 (`k = 2`, `currSum = 0`):**
   - Chọn `3` (`idx = 4`) $\implies$ `currSum = 3`.
   - Chọn `2` (`idx = 2`) $\implies$ `currSum = 5 == target` $\implies$ xong tập `(3, 2)`!
4. **Còn `k = 1`:**
   - Lập tức trả về `true` (tập cuối cùng còn lại chính là `(3, 2)` có tổng = `5`).

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

### Cách 1: Backtracking từng tập + Cắt tỉa mạnh ⭐ (Khuyên dùng)

```java
import java.util.Arrays;

class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        // Tổng không chia hết cho k -> không thể chia
        if (totalSum % k != 0) {
            return false;
        }

        int target = totalSum / k;
        Arrays.sort(nums);

        // Phần tử lớn nhất vượt quá tổng mục tiêu -> vô nghiệm
        if (nums[nums.length - 1] > target) {
            return false;
        }

        boolean[] used = new boolean[nums.length];
        return backtrack(nums, k, target, 0, nums.length - 1, used);
    }

    private boolean backtrack(int[] nums, int k, int target, int currSum, int startIdx, boolean[] used) {
        // Khi chỉ còn 1 tập hợp cuối cùng, tổng các phần tử còn lại chắc chắn bằng target
        if (k == 1) {
            return true;
        }

        // Đã lấp đầy 1 tập hợp -> chuyển sang xây dựng tập hợp tiếp theo từ phần tử lớn nhất chưa dùng
        if (currSum == target) {
            return backtrack(nums, k - 1, target, 0, nums.length - 1, used);
        }

        for (int i = startIdx; i >= 0; i--) {
            if (used[i] || currSum + nums[i] > target) {
                continue;
            }

            // Cắt tỉa nhánh trùng lặp: nếu phần tử trước (giá trị bằng nhau) ở cùng tầng không được chọn thì bỏ qua
            if (i < startIdx && nums[i] == nums[i + 1] && !used[i + 1]) {
                continue;
            }

            used[i] = true;
            if (backtrack(nums, k, target, currSum + nums[i], i - 1, used)) {
                return true;
            }
            used[i] = false;

            // Phần tử lớn nhất còn lại không thể tạo được tập hợp hợp lệ -> không tồn tại cách chia
            if (currSum == 0) {
                return false;
            }
        }

        return false;
    }
}
```

---

### Cách 2 (Tham khảo): Bitmask Dynamic Programming $\mathcal{O}(N \cdot 2^N)$

```java
import java.util.Arrays;

class SolutionBitmaskDP {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int n = nums.length;
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        if (totalSum % k != 0) return false;

        int target = totalSum / k;
        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) continue;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && dp[mask] + nums[i] <= target) {
                    int nextMask = mask | (1 << i);
                    dp[nextMask] = (dp[mask] + nums[i]) % target;
                }
            }
        }

        return dp[totalMasks - 1] == 0;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`if (k == 1) return true;`**:
   - Tiết kiệm toàn bộ nhánh tìm kiếm cho tập hợp thứ $k$, vì tổng còn lại đương nhiên bằng `target`.
2. **`if (currSum == target) return backtrack(nums, k - 1, target, 0, nums.length - 1, used);`**:
   - Khi một tập đã đủ `target`, reset `currSum = 0`, giảm `k` đi `1`, và quay lại `nums.length - 1` để tiếp tục lấy phần tử lớn nhất chưa sử dụng cho tập mới.
3. **`if (i < startIdx && nums[i] == nums[i + 1] && !used[i + 1]) continue;`**:
   - Nếu có nhiều số giống nhau liên tiếp, chỉ cho phép thử chọn số đầu tiên; các số giống nhau đứng sau sẽ bị bỏ qua nếu số trước đó vừa backtrack về `false`.
4. **`if (currSum == 0) return false;`**:
   - Mấu chốt tăng tốc độ: nếu không thể đặt phần tử đầu tiên của tập hợp mới vào bất cứ tổ hợp hợp lệ nào, lập tức kết luận không thể chia.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **Trường hợp xấu nhất về lý thuyết:** $\mathcal{O}(k \cdot 2^N)$ (hoặc $\mathcal{O}(N \cdot 2^N)$ nếu dùng Bitmask DP).
- Với $N \le 16$, nhờ sắp xếp giảm dần, bỏ qua phần tử trùng và cắt nhánh `currSum == 0`, số lượng trạng thái thực tế duyệt qua rất nhỏ, chạy trong vài mili-giây.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(N)$**:
  - Dùng mảng `used` kích thước $N$ và ngăn xếp đệ quy (call stack) sâu tối đa $N$. (Nhẹ hơn đáng kể so với mảng $\mathcal{O}(2^N)$ của Bitmask DP).

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Dấu hiệu nhận biết Bitmask / Backtracking:**
   - Khi thấy ràng buộc $N \le 16$ hoặc $N \le 20$, đó là tín hiệu kinh điển cho thuật toán hàm mũ ($2^N$) như Quay lui có cắt tỉa hoặc Quy hoạch động trạng thái Bitmask.
2. **Hai góc nhìn quay lui cho bài toán phân hoạch:**
   - *Góc nhìn 1 (chọn giỏ cho từng số):* có thể cắt tỉa bằng cách tránh 2 giỏ có cùng tổng hiện tại (`buckets[j] == buckets[j - 1]`).
   - *Góc nhìn 2 (chọn số cho từng tập):* mạnh mẽ hơn khi kết hợp sắp xếp giảm dần + chặn trùng giá trị + `currSum == 0` return `false`.
3. **Liên hệ các bài toán cùng họ:**
   - **LeetCode 416 - Partition Equal Subset Sum:** trường hợp đặc biệt $k = 2$ (nhưng $N \le 200$ nên phải dùng DP cái túi 0/1).
   - **LeetCode 473 - Matchsticks to Square:** trường hợp đặc biệt $k = 4$ (xếp que diêm thành hình vuông).
