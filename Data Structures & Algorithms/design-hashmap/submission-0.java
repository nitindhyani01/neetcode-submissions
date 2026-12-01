class MyHashMap {
    private static class Node {
        int key, val;
        Node next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    private static final int SIZE = 1009;
    private Node[] buckets;

    public MyHashMap() {
        buckets = new Node[SIZE];
        for (int i = 0; i < SIZE; i++) {
            buckets[i] = new Node(-1, -1);
        }
    }

    private int hash(int key) {
        return key % SIZE;
    }

    public void put(int key, int value) {
        Node prev = findPrev(key);
        if (prev.next != null) {
            prev.next.val = value;
        } else {
            prev.next = new Node(key, value);
        }
    }

    public int get(int key) {
        Node prev = findPrev(key);
        return (prev.next != null) ? prev.next.val : -1;
    }

    public void remove(int key) {
        Node prev = findPrev(key);
        if (prev.next != null) {
            prev.next = prev.next.next;
        }
    }
    private Node findPrev(int key) {
        int index = hash(key);
        Node curr = buckets[index];
        while (curr.next != null && curr.next.key != key) {
            curr = curr.next;
        }
        return curr;
    }
}