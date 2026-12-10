# 📚 Giải thích Chi tiết Bài 722 - Remove Comments

**Mục tiêu:** Cho mảng chuỗi `source` biểu diễn từng dòng của một chương trình C++. Hãy loại bỏ toàn bộ **line comment (`//...`)** và **block comment (`/* ... */`)**, xóa các dòng trống phát sinh sau khi lọc, và ghép nối phần trước/sau của một block comment nhiều dòng lại với nhau (vì ký tự xuống dòng nằm bên trong block comment cũng bị xóa).

---

## 🎯 Phân tích bài toán

### 1. Hai trạng thái của Bộ phân tích cú pháp (State Machine)
Tại mọi ký tự khi duyệt tuần tự từng dòng từ trái sang phải, chương trình luôn ở một trong **2 trạng thái**:
1. **`inBlock = false` (Code bình thường):**
   - Gặp `"//"`: đây là comment một dòng $\implies$ bỏ qua phần còn lại của dòng hiện tại (`break`).
   - Gặp `"/*"`: mở block comment $\implies$ chuyển `inBlock = true` và nhảy qua 2 ký tự (`i++` cộng thêm `i++` của vòng lặp) để tránh nhận nhầm `"/*/"` là đóng comment.
   - Ký tự khác: giữ lại bằng cách nối vào `currentLine`.
2. **`inBlock = true` (Đang ở bên trong `/* ... */`):**
   - Mọi ký tự (kể cả `"//"`, `"/*"`, và ký tự xuống dòng ngầm giữa các phần tử `source[i]`) đều bị bỏ qua.
   - Chỉ khi gặp `"*/"` mới chuyển `inBlock = false` và nhảy qua 2 ký tự.

### 2. Quy tắc xuất dòng (`!inBlock && currentLine.length() > 0`)
- Tại cuối mỗi dòng `source[i]`:
  - Nếu `inBlock == true`: ký tự xuống dòng ngầm ở cuối dòng này nằm **bên trong** block comment nên bị xóa $\implies$ **không** đẩy `currentLine` vào `result` và **không** xóa `currentLine`, để phần code trước `/*` tiếp tục nối liền với phần code sau `*/` ở các dòng sau!
  - Nếu `inBlock == false`:
    - Nếu `currentLine` khác rỗng (`length() > 0`), thêm vào `result` và đặt lại `currentLine.setLength(0)`.
    - Nếu `currentLine` rỗng, bỏ qua đúng theo yêu cầu không xuất dòng trống.

---

## 🔍 Các hướng tiếp cận (Approaches Comparison)

| Tiêu chí | Cách 1: Gộp toàn bộ thành 1 chuỗi với `\n` + Regex | Cách 2: Máy trạng thái duyệt từng dòng (`inBlock` + `StringBuilder`) ⭐ |
| :--- | :--- | :--- |
| **Độ phức tạp Thời gian** | $\mathcal{O}(S)$ (tốn thêm chi phí nối/tách chuỗi và engine Regex) | **$\mathcal{O}(S)$** ($S$: tổng số ký tự toàn bộ `source`) |
| **Độ phức tạp Bộ nhớ** | $\mathcal{O}(S)$ (tạo chuỗi khổng lồ chứa `\n` rồi tách lại) | **$\mathcal{O}(L)$** bộ nhớ đệm dòng (ngoài danh sách kết quả) |
| **Đánh giá** | Dễ mắc bẫy non-greedy / multiline của Regex | **Tường minh, dễ kiểm soát mọi trường hợp biên như `"/*/"`** |

---

## 📐 Chứng minh tính đúng đắn (Correctness Proof)

1. **Ưu tiên comment xuất hiện trước & không chồng lấn:**
   - Khi `inBlock == false`, vòng lặp quét `i` từ trái sang phải từng ký tự một. Cặp ký tự đầu tiên là `"//"` hoặc `"/*"` sẽ lập tức kích hoạt trạng thái tương ứng và bỏ qua mọi dấu hiệu nằm sau nó trong comment.
   - Khi gặp `"/*"`, con trỏ nhảy tiến thêm `2` vị trí (từ `i` sang `i + 2`), nên chuỗi `"/*/"` có dấu `'/'` cuối ở vị trí `i + 2` không thể ghép với `'*'` ở `i + 1` để đóng comment sớm.
2. **Bảo toàn xuống dòng ngầm:**
   - Mỗi phần tử `source[k]` kết thúc bằng một ký tự `\n` ngầm. Ký tự `\n` này chỉ bị xóa khi và chỉ khi trạng thái ở cuối `source[k]` là `inBlock == true` — tức chính xác là lúc `\n` nằm trong một block comment.
   - Nếu block comment bắt đầu và kết thúc trên các dòng khác nhau (`a/*...\n...*/b`), `currentLine` giữ `"a"` qua ranh giới dòng và chỉ chốt khi `inBlock` trở về `false`, tạo ra `"ab"`.
   - Ngược lại, nếu một dòng chỉ chứa comment (`/*...*/` hoặc `//...`) và `currentLine` rỗng khi kết thúc ở trạng thái `!inBlock`, điều kiện `currentLine.length() > 0` loại bỏ dòng trống đó. $\blacksquare$

---

## ⭐ GIẢI PHÁP TỐI ƯU (Best Solution): Duyệt Máy Trạng Thái Theo Dòng

### 💡 Thuật toán chi tiết
1. Khởi tạo `result = new ArrayList<>()`, `currentLine = new StringBuilder()`, `inBlock = false`.
2. Duyệt từng chuỗi `line` trong `source`:
   - Duyệt chỉ số `i` từ `0` đến `line.length() - 1`:
     - Nếu `inBlock`: nếu gặp `"*/"` tại `(i, i + 1)`, đặt `inBlock = false` và tăng `i++`.
     - Ngược lại (`!inBlock`):
       - Nếu gặp `"//"` tại `(i, i + 1)`: `break`.
       - Nếu gặp `"/*"` tại `(i, i + 1)`: đặt `inBlock = true` và tăng `i++`.
       - Khác: `currentLine.append(line.charAt(i))`.
   - Sau vòng lặp ký tự: nếu `!inBlock && currentLine.length() > 0`, thêm `currentLine.toString()` vào `result` rồi gọi `currentLine.setLength(0)`.
3. Trả về `result`.

---

### 📊 Minh họa trực quan (Visual Walkthrough)

Với `source = ["a/*comment", "line", "more_comment*/b"]`:

| Dòng | Trạng thái đầu | Diễn biến trong dòng | `currentLine` cuối dòng | `inBlock` cuối dòng | Xuất ra `result`? |
| :--- | :---: | :--- | :---: | :---: | :--- |
| `"a/*comment"` | `false` | Đọc `'a'`, gặp `"/*"` $\to$ `inBlock = true` | `"a"` | `true` | Không (vì `inBlock == true`) |
| `"line"` | `true` | Không thấy `"*/"` $\to$ bỏ qua hết | `"a"` | `true` | Không |
| `"more_comment*/b"` | `true` | Gặp `"*/"` $\to$ `inBlock = false`, đọc `'b'` | `"ab"` | `false` | **Có $\to$ `"ab"`**, reset buffer ✅ |

---

## 💻 Cài đặt Thuật toán Chi tiết (Java Implementation)

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> removeComments(String[] source) {
        List<String> result = new ArrayList<>();
        StringBuilder currentLine = new StringBuilder();
        boolean inBlock = false;

        for (String line : source) {
            int n = line.length();
            for (int i = 0; i < n; i++) {
                if (inBlock) {
                    // Đang trong block comment -> chỉ tìm dấu đóng "*/" không chồng lấn
                    if (i + 1 < n && line.charAt(i) == '*' && line.charAt(i + 1) == '/') {
                        inBlock = false;
                        i++; // Bỏ qua cả 2 ký tự '*' và '/'
                    }
                } else {
                    if (i + 1 < n && line.charAt(i) == '/' && line.charAt(i + 1) == '/') {
                        // Gặp line comment "//" -> bỏ qua toàn bộ phần còn lại của dòng
                        break;
                    } else if (i + 1 < n && line.charAt(i) == '/' && line.charAt(i + 1) == '*') {
                        // Gặp mở block comment "/*" -> chuyển trạng thái và nhảy qua cả 2 ký tự
                        inBlock = true;
                        i++;
                    } else {
                        currentLine.append(line.charAt(i));
                    }
                }
            }

            // Chỉ chốt dòng hiện tại khi KHÔNG còn nằm trong block comment (vì newline trong /* ... */ bị xóa)
            if (!inBlock && currentLine.length() > 0) {
                result.add(currentLine.toString());
                currentLine.setLength(0);
            }
        }

        return result;
    }
}
```

---

## 🔍 Giải thích từng dòng lệnh chi tiết (Line-by-Line Walkthrough)

1. **`boolean inBlock = false;` và `StringBuilder currentLine = new StringBuilder();`**:
   - Hai biến này phải đặt **bên ngoài** vòng `for (String line : source)` vì cả trạng thái block comment lẫn nội dung trước `/*` đều cần duy trì xuyên suốt qua nhiều dòng.
2. **`i++;` khi gặp `"/*"` hoặc `"*/"`**:
   - Kết hợp với `i++` ở đầu bước lặp kế tiếp của `for`, con trỏ dịch đúng **2 bước**. Nhờ đó chuỗi `"/*/"` hoặc `"*/*"` không bị đọc chồng lấn.
3. **`if (!inBlock && currentLine.length() > 0)`**:
   - Đảm bảo 2 yêu cầu cùng lúc: nối liền phần code vắt ngang qua block comment nhiều dòng, và loại bỏ mọi dòng rỗng sau khi xóa comment.

---

## ⏱️ Đánh giá Độ phức tạp (Complexity Analysis)

### Độ phức tạp Thời gian (Time Complexity)
- **$\mathcal{O}(S)$**, với $S = \sum_{i} \text{source}[i].\text{length}() \le 100 \times 80 = 8000$:
  - Mỗi ký tự trong `source` được xét đúng 1 lần trong $\mathcal{O}(1)$.

### Độ phức tạp Không gian (Space Complexity)
- **$\mathcal{O}(S)$** (tổng dung lượng danh sách kết quả trả về; bộ nhớ phụ ngoài output chỉ là `StringBuilder` tối đa cỡ một dòng sau khi gộp).

---

## 💡 Bài học kinh nghiệm & Mẹo phỏng vấn (Key Takeaways & Interview Tips)

1. **Ba test case "bẫy" cần tự kiểm tra khi phỏng vấn bài này:**
   - `"/*/"` (không được đóng comment ngay vì trùng dấu `'*'`).
   - `["a/*comment", "line", "more*/b"]` (xuống dòng ngầm trong block comment bị xóa $\to$ `["ab"]`).
   - `["  // comment"]` (khoảng trắng trước `//` vẫn là một dòng không rỗng $\to$ giữ lại `"  "`!).
