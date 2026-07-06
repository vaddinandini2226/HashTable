/*
 * Program: Hash Table Implementation using Linked List with Separate Chaining
 * Description:
 * This program implements a Hash Table using an array of linked lists (separate
 * chaining) to store and count the frequency of words in a paragraph. Each word
 * is hashed to a bucket using its hash code, duplicate words have their count
 * incremented, and the contents of each bucket are displayed.
 */
package  datastructures;
class MyMapNode {

    String key;
    int value;
    MyMapNode next;

    public MyMapNode(String key, int value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

class MyHashTable {

    private static final int SIZE = 10;

    MyMapNode[] table = new MyMapNode[SIZE];

    private int getIndex(String key) {
        return Math.abs(key.hashCode()) % SIZE;
    }

    public void add(String key) {

        int index = getIndex(key);

        if (table[index] == null) {
            table[index] = new MyMapNode(key, 1);
            return;
        }

        MyMapNode curr = table[index];

        while (curr != null) {

            if (curr.key.equals(key)) {
                curr.value++;
                return;
            }

            if (curr.next == null)
                break;

            curr = curr.next;
        }

        curr.next = new MyMapNode(key, 1);
    }

    public void print() {

        for (int i = 0; i < SIZE; i++) {

            if (table[i] != null) {

                System.out.println("Bucket " + i);

                MyMapNode curr = table[i];

                while (curr != null) {
                    System.out.println(curr.key + " -> " + curr.value);
                    curr = curr.next;
                }

                System.out.println();
            }
        }
    }
}

public class HashTable {

    public static void main(String[] args) {

        String paragraph =
                "Paranoids are not paranoid because they are paranoid " +
                "but because they keep putting themselves deliberately " +
                "into paranoid avoidable situations";

        paragraph = paragraph.toLowerCase();

        String[] words = paragraph.split(" ");

        MyHashTable table = new MyHashTable();

        for (String word : words) {
            table.add(word);
        }

        table.print();
    }
}