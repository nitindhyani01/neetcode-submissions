class MyHashSet {
    private static class Node {
        int key;
        Node next;
        Node(int key) {
            this.key = key;
        }
    }

    private final int SIZE = 10007;
    private final Node[] buckets;

    public MyHashSet() {
        buckets = new Node[SIZE];
    }

    private int hash(int key) {
        return key % SIZE;
    }

    public void add(int key) {
        int idx = hash(key);
        if (buckets[idx] == null) {
            buckets[idx] = new Node(key);
            return;
        }
        Node curr = buckets[idx];
        while (true) {
            if (curr.key == key) return;
            if (curr.next == null) break;
            curr = curr.next;
        }
        curr.next = new Node(key);
    }

    public void remove(int key) {
        int idx = hash(key);
        Node curr = buckets[idx];
        if (curr == null) return;

        if (curr.key == key) {
            buckets[idx] = curr.next;
            return;
        }
        while (curr.next != null) {
            if (curr.next.key == key) {
                curr.next = curr.next.next;
                return;
            }
            curr = curr.next;
        }
    }

    public boolean contains(int key) {
        int idx = hash(key);
        Node curr = buckets[idx];
        while (curr != null) {
            if (curr.key == key) return true;
            curr = curr.next;
        }
        return false;
    }
}