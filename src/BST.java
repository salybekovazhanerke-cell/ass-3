import java.util.*;

public class BST<K extends Comparable<K>, V> implements Iterable<BST<K, V>.Entry> {

    private class Node {
        K key;
        V val;
        Node left, right;

        Node(K key, V val) {
            this.key = key;
            this.val = val;
        }
    }

    public class Entry {
        private K key;
        private V value;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() { return key; }
        public V getValue() { return value; }
    }

    private Node root;
    private int size;

    public void put(K key, V val) {
        if (root == null) {
            root = new Node(key, val);
            size++;
            return;
        }

        Node current = root;

        while (true) {
            int cmp = key.compareTo(current.key);

            if (cmp < 0) {
                if (current.left == null) {
                    current.left = new Node(key, val);
                    size++;
                    return;
                }
                current = current.left;
            } else if (cmp > 0) {
                if (current.right == null) {
                    current.right = new Node(key, val);
                    size++;
                    return;
                }
                current = current.right;
            } else {
                current.val = val;
                return;
            }
        }
    }

    public V get(K key) {
        Node current = root;

        while (current != null) {
            int cmp = key.compareTo(current.key);

            if (cmp < 0) current = current.left;
            else if (cmp > 0) current = current.right;
            else return current.val;
        }
        return null;
    }

    public int size() {
        return size;
    }

    public Iterator<Entry> iterator() {
        return new Iterator<Entry>() {
            Stack<Node> stack = new Stack<>();
            Node current = root;

            {
                while (current != null) {
                    stack.push(current);
                    current = current.left;
                }
            }

            public boolean hasNext() {
                return !stack.isEmpty();
            }

            public Entry next() {
                Node node = stack.pop();
                Entry res = new Entry(node.key, node.val);

                if (node.right != null) {
                    Node temp = node.right;
                    while (temp != null) {
                        stack.push(temp);
                        temp = temp.left;
                    }
                }

                return res;
            }
        };
    }

    public void delete(K key) {
        root = deleteIter(root, key);
    }

    private Node deleteIter(Node root, K key) {
        Node parent = null;
        Node current = root;

        while (current != null && !current.key.equals(key)) {
            parent = current;
            if (key.compareTo(current.key) < 0) current = current.left;
            else current = current.right;
        }

        if (current == null) return root;

        if (current.left == null || current.right == null) {
            Node newCurr = (current.left != null) ? current.left : current.right;

            if (parent == null) return newCurr;

            if (current == parent.left) parent.left = newCurr;
            else parent.right = newCurr;

            size--;
        } else {
            Node p = null;
            Node temp = current.right;

            while (temp.left != null) {
                p = temp;
                temp = temp.left;
            }

            current.key = temp.key;
            current.val = temp.val;

            if (p != null) p.left = temp.right;
            else current.right = temp.right;

            size--;
        }

        return root;
    }
}