class Solution {
    public int findLength(int[] nums1, int[] nums2) {
        // Đảm bảo nums2 là mảng ngắn hơn để tối ưu bộ nhớ DP về O(min(m, n))
        if (nums1.length < nums2.length) {
            return findLength(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int[] dp = new int[n + 1];
        int maxLen = 0;

        for (int i = 1; i <= m; i++) {
            // Duyệt ngược j từ n về 1 để sử dụng lại dp[j - 1] của hàng trước đó (i - 1)
            for (int j = n; j >= 1; j--) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[j] = dp[j - 1] + 1;
                    if (dp[j] > maxLen) {
                        maxLen = dp[j];
                    }
                } else {
                    // Mảng con phải liên tiếp -> khác nhau thì reset độ dài về 0
                    dp[j] = 0;
                }
            }
        }

        return maxLen;
    }
}
