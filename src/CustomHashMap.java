import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
class Node<K, V> {
    K key;
    V val;
    Node<K, V> next;

    Node(K key, V val) {
        this.key = key;
        this.val = val;
    }
}

class CustomHashMap<K, V> {

    private final int INITIAL_SIZE = 4;
    private final int MAX_CAPACITY = 1 << 30;
    private final float LOAD_FACTOR = 0.75f;

    private Node<K, V>[] map;
    private int size;

    @SuppressWarnings("unchecked")
    CustomHashMap() {
        this.map = (Node<K, V>[]) new Node[INITIAL_SIZE];
        this.size = 0;
    }

    public V get(K key) {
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

    public void put(K key, V val) {
        int index = getIndex(key);
        Node<K, V> curr = map[index];

        // update if exists
        while (curr != null) {
            if (curr.key.equals(key)) {
                curr.val = val;
                return;
            }
            curr = curr.next;
        }

        // insert at head
        Node<K, V> newNode = new Node<>(key, val);
        newNode.next = map[index];
        map[index] = newNode;
        size++;

        // rehash if needed
        if (size > LOAD_FACTOR * map.length) {
            rehash(map.length * 2);
        }
    }

    @SuppressWarnings("unchecked")
    private void rehash(int newSize) {
        if (newSize > MAX_CAPACITY) {
            System.out.println("Cannot resize more than MAX_CAPACITY");
            return;
        }

        System.out.println("Rehashing to size: " + newSize);

        Node<K, V>[] oldMap = map;
        map = (Node<K, V>[]) new Node[newSize];
        size = 0;

        for (Node<K, V> node : oldMap) {
            while (node != null) {
                put(node.key, node.val);
                node = node.next;
            }
        }
    }

    public void remove(K key) {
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
        int h = (key == null) ? 0 : key.hashCode();
        h = h ^ (h >>> 16);
        return h & (map.length - 1);
    }

    private int tableSizeFor(int cap) {
        int n = cap - 1;
        n |= n >>> 1;
        n |= n >>> 2;
        n |= n >>> 4;
        n |= n >>> 8;
        n |= n >>> 16;

        if (n < 0) return 1;
        if (n >= MAX_CAPACITY) return MAX_CAPACITY;
        return n + 1;
    }

    public int size() {
        return size;
    }
}