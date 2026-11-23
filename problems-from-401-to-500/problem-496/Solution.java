import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> firstIndex = new HashMap<>();

        int degree = 0;
        int minLength = 0;

        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];
            firstIndex.putIfAbsent(val, i);

            int freq = count.getOrDefault(val, 0) + 1;
            count.put(val, freq);

            if (freq > degree) {
                // Tìm thấy bậc mới lớn hơn -> cập nhật ngay độ dài mảng con ngắn nhất
                degree = freq;
                minLength = i - firstIndex.get(val) + 1;
            } else if (freq == degree) {
                // Cùng đạt bậc tối đa -> chọn đoạn có độ dài nhỏ hơn
                minLength = Math.min(minLength, i - firstIndex.get(val) + 1);
            }
        }

        return minLength;
    }
}
