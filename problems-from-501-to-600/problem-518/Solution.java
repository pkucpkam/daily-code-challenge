import java.util.ArrayList;
import java.util.List;

class MyCalendarTwo {
    // Danh sách tất cả các sự kiện đã đặt thành công
    private final List<int[]> bookings;
    // Danh sách các khoảng thời gian đã bị đặt chồng 2 lần (double-booked)
    private final List<int[]> overlaps;

    public MyCalendarTwo() {
        this.bookings = new ArrayList<>();
        this.overlaps = new ArrayList<>();
    }

    public boolean book(int startTime, int endTime) {
        // 1. Nếu khoảng mới giao với bất kỳ vùng đã chồng 2 lần nào -> gây chồng 3 lần (triple booking)
        for (int[] overlap : overlaps) {
            if (Math.max(overlap[0], startTime) < Math.min(overlap[1], endTime)) {
                return false;
            }
        }

        // 2. Hợp lệ -> ghi nhận các đoạn giao mới phát sinh với những sự kiện cũ vào overlaps
        for (int[] booking : bookings) {
            int overlapStart = Math.max(booking[0], startTime);
            int overlapEnd = Math.min(booking[1], endTime);
            if (overlapStart < overlapEnd) {
                overlaps.add(new int[]{overlapStart, overlapEnd});
            }
        }

        bookings.add(new int[]{startTime, endTime});
        return true;
    }
}

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * MyCalendarTwo obj = new MyCalendarTwo();
 * boolean param_1 = obj.book(startTime,endTime);
 */
