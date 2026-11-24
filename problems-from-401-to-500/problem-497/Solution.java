import java.util.Arrays;

class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        // Tổng không chia hết cho k hoặc số phần tử ít hơn k -> không thể chia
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
