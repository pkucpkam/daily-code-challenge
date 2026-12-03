class Solution {
    public int minimumDeleteSum(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        // dp[j]: tổng ASCII nhỏ nhất cần xóa để s1[0..i-1] và s2[0..j-1] bằng nhau
        int[] dp = new int[n + 1];

        // Trường hợp cơ sở i = 0: phải xóa toàn bộ tiền tố của s2
        for (int j = 1; j <= n; j++) {
            dp[j] = dp[j - 1] + s2.charAt(j - 1);
        }

        for (int i = 1; i <= m; i++) {
            int c1 = s1.charAt(i - 1);
            int prevDiag = dp[0]; // Lưu giá trị dp[i - 1][j - 1]
            dp[0] += c1;          // Trường hợp j = 0: phải xóa toàn bộ tiền tố của s1

            for (int j = 1; j <= n; j++) {
                int temp = dp[j];
                int c2 = s2.charAt(j - 1);

                if (c1 == c2) {
                    // Hai ký tự giống nhau -> giữ lại, không tốn chi phí xóa
                    dp[j] = prevDiag;
                } else {
                    // Chọn xóa ký tự cuối của s1 hoặc của s2 sao cho tổng nhỏ hơn
                    dp[j] = Math.min(dp[j] + c1, dp[j - 1] + c2);
                }

                prevDiag = temp;
            }
        }

        return dp[n];
    }
}
