class Solution {
    public boolean isOneBitCharacter(int[] bits) {
        // Mọi bit 0 đứng trước bit cuối đều kết thúc một ký tự, nên chỉ dãy bit 1 liên tiếp ngay trước bit 0 cuối cùng mới quyết định kết quả.
        int ones = 0;
        int i = bits.length - 2;

        while (i >= 0 && bits[i] == 1) {
            ones++;
            i--;
        }

        // Nếu số lượng bit 1 liên tiếp là chẵn, chúng tự ghép cặp (11); bit 0 cuối cùng đứng một mình (true).
        // Nếu lẻ, bit 1 thừa sẽ ghép với bit 0 cuối tạo thành ký tự 2-bit (10) -> false.
        return ones % 2 == 0;
    }
}
