class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        // Vì mọi phần tử nums[i] >= 1 nên tích bất kỳ luôn >= 1, không thể nhỏ hơn hẳn k <= 1
        if (k <= 1) {
            return 0;
        }

        int left = 0;
        int product = 1;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {
            product *= nums[right];

            // Thu hẹp cửa sổ từ bên trái cho đến khi tích nhỏ hơn hẳn k
            while (product >= k) {
                product /= nums[left];
                left++;
            }

            // Mọi mảng con kết thúc tại right và bắt đầu trong [left..right] đều hợp lệ
            count += right - left + 1;
        }

        return count;
    }
}
