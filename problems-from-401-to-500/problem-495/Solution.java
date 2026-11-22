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
