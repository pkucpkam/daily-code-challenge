class Solution {
    public String toLowerCase(String s) {
        char[] chars = s.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            // Trong bảng mã ASCII, chữ hoa ('A'..'Z': 65..90) cách chữ thường ('a'..'z': 97..122) đúng 32
            if (chars[i] >= 'A' && chars[i] <= 'Z') {
                chars[i] = (char) (chars[i] + 32);
            }
        }

        return new String(chars);
    }
}
