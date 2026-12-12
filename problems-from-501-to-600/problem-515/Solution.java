/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int len = 0;
        for (ListNode curr = head; curr != null; curr = curr.next) {
            len++;
        }

        int baseSize = len / k;
        int extra = len % k; // 'extra' phần đầu tiên sẽ có thêm 1 nút

        ListNode[] parts = new ListNode[k];
        ListNode curr = head;

        for (int i = 0; i < k && curr != null; i++) {
            parts[i] = curr;
            int partSize = baseSize + (i < extra ? 1 : 0);

            // Di chuyển tới nút cuối cùng của phần hiện tại
            for (int step = 1; step < partSize; step++) {
                curr = curr.next;
            }

            // Ngắt liên kết giữa phần hiện tại và phần tiếp theo
            ListNode nextPart = curr.next;
            curr.next = null;
            curr = nextPart;
        }

        return parts;
    }
}
