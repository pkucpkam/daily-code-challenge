class MyHashSet {
    private static final int BUCKET_COUNT = 10007;

    private static class Node {
        int key;
        Node next;

        Node(int key, Node next) {
            this.key = key;
            this.next = next;
        }
    }

    private final Node[] buckets;

    public MyHashSet() {
        this.buckets = new Node[BUCKET_COUNT];
    }

    private int hash(int key) {
        return key % BUCKET_COUNT;
    }

    public void add(int key) {
        int idx = hash(key);
        Node curr = buckets[idx];

        // Kiểm tra trùng lặp trước khi thêm để đảm bảo tính chất tập hợp
        while (curr != null) {
            if (curr.key == key) {
                return;
            }
            curr = curr.next;
        }

        // Chèn vào đầu danh sách liên kết của bucket trong O(1)
        buckets[idx] = new Node(key, buckets[idx]);
    }

    public void remove(int key) {
        int idx = hash(key);
        Node curr = buckets[idx];
        Node prev = null;

        while (curr != null) {
            if (curr.key == key) {
                if (prev == null) {
                    buckets[idx] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }

    public boolean contains(int key) {
        int idx = hash(key);
        Node curr = buckets[idx];

        while (curr != null) {
            if (curr.key == key) {
                return true;
            }
            curr = curr.next;
        }

        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */
