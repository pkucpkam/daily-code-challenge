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
