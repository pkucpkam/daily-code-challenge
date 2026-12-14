import java.util.TreeMap;

class MyCalendar {
    // Lưu các khoảng [start, end) đã đặt theo thứ tự tăng dần của start
    private final TreeMap<Integer, Integer> calendar;

    public MyCalendar() {
        this.calendar = new TreeMap<>();
    }

    public boolean book(int startTime, int endTime) {
        // Kiểm tra sự kiện gần nhất bắt đầu <= startTime
        Integer prevStart = calendar.floorKey(startTime);
        if (prevStart != null && calendar.get(prevStart) > startTime) {
            return false;
        }

        // Kiểm tra sự kiện gần nhất bắt đầu >= startTime
        Integer nextStart = calendar.ceilingKey(startTime);
        if (nextStart != null && nextStart < endTime) {
            return false;
        }

        calendar.put(startTime, endTime);
        return true;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */
