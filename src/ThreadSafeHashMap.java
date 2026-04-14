class ThreadSafeHashMap<K, V> {

    private final int INITIAL_SIZE = 4;
    private final int MAX_CAPACITY = 1 << 30;
    private final float LOAD_FACTOR = 0.75f;

    private Node<K, V>[] map;
    private int size;

    ThreadSafeHashMap() {
        this.map = (Node<K, V>[]) new Node[INITIAL_SIZE];
        this.size = 0;
    }

    public synchronized V get(K key) {
        Node<K, V> node = findNode(key);
        return node == null ? null : node.val;
    }

    private Node<K, V> findNode(K key) {
        int index = getIndex(key);
        Node<K, V> curr = map[index];

        while (curr != null) {
            if (curr.key.equals(key)) {
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }

    public synchronized void put(K key, V val) {
        int index = getIndex(key);
        Node<K, V> curr = map[index];

        while (curr != null) {
            if (curr.key.equals(key)) {
                curr.val = val;
                return;
            }
            curr = curr.next;
        }

        Node<K, V> newNode = new Node<>(key, val);
        newNode.next = map[index];
        map[index] = newNode;
        size++;

        if (size > LOAD_FACTOR * map.length) {
            rehash(map.length * 2);
        }
    }

    private void rehash(int newSize) {
        if (newSize > MAX_CAPACITY) return;

        Node<K, V>[] oldMap = map;
        map = (Node<K, V>[]) new Node[newSize];
        size = 0;

        for (Node<K, V> node : oldMap) {
            while (node != null) {
                put(node.key, node.val); // safe: already synchronized
                node = node.next;
            }
        }
    }

    public synchronized void remove(K key) {
        int index = getIndex(key);
        Node<K, V> curr = map[index];
        Node<K, V> prev = null;

        while (curr != null) {
            if (curr.key.equals(key)) {
                if (prev == null) {
                    map[index] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                size--;
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }

    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % map.length;
    }

    public synchronized int size() {
        return size;
    }
}