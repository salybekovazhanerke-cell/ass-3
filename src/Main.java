import java.util.Random;

public class Main {
    public static void main(String[] args) {

        // 🔹 HashTable тест
        MyHashTable<Student, String> table = new MyHashTable<>(11);
        Random rand = new Random();

        for (int i = 0; i < 10000; i++) {
            Student s = new Student(i, "Name" + i, rand.nextInt(50));
            table.put(s, "Student" + i);
        }

        table.printBuckets();

        // 🔹 BST тест
        BST<Integer, String> tree = new BST<>();

        tree.put(5, "A");
        tree.put(3, "B");
        tree.put(7, "C");
        tree.put(2, "D");
        tree.put(4, "E");

        for (var elem : tree) {
            System.out.println("key: " + elem.getKey() + " value: " + elem.getValue());
        }
    }
}